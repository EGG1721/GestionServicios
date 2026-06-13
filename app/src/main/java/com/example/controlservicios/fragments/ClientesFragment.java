package com.example.controlservicios.fragments;

import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.widget.PopupMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.controlservicios.R;
import com.example.controlservicios.adapters.ClienteAdapter;
import com.example.controlservicios.data.AppDatabase;
import com.example.controlservicios.data.Cliente;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

/**
 * Pantalla de Clientes: lista, búsqueda, alta, edición y eliminación
 * de la entidad principal (Cliente).
 */
public class ClientesFragment extends Fragment {

    private AppDatabase db;
    private ClienteAdapter adapter;
    private RecyclerView recyclerClientes;
    private TextView tvClientesVacio;
    private EditText edtBuscarCliente;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                              @Nullable Bundle savedInstanceState) {
        View vista = inflater.inflate(R.layout.fragment_clientes, container, false);

        db = AppDatabase.getInstancia(requireContext());

        recyclerClientes = vista.findViewById(R.id.recyclerClientes);
        tvClientesVacio = vista.findViewById(R.id.tvClientesVacio);
        edtBuscarCliente = vista.findViewById(R.id.edtBuscarCliente);
        FloatingActionButton fabAgregarCliente = vista.findViewById(R.id.fabAgregarCliente);

        recyclerClientes.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new ClienteAdapter(db.clienteDao().listar(), new ClienteAdapter.OnClienteClickListener() {
            @Override
            public void onClick(Cliente cliente) {
                mostrarDetalleCliente(cliente);
            }

            @Override
            public void onLongClick(Cliente cliente, View vistaAncla) {
                mostrarMenuCliente(cliente, vistaAncla);
            }
        });
        recyclerClientes.setAdapter(adapter);

        actualizarEstadoVacio();

        fabAgregarCliente.setOnClickListener(v -> mostrarDialogoCliente(null));

        edtBuscarCliente.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filtrarClientes(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        return vista;
    }

    @Override
    public void onResume() {
        super.onResume();
        // Refresca la lista respetando el texto de búsqueda actual.
        filtrarClientes(edtBuscarCliente.getText().toString());
    }

    private void filtrarClientes(String filtro) {
        List<Cliente> resultado;
        if (filtro == null || filtro.trim().isEmpty()) {
            resultado = db.clienteDao().listar();
        } else {
            resultado = db.clienteDao().buscar(filtro.trim());
        }
        adapter.actualizarLista(resultado);
        actualizarEstadoVacio();
    }

    private void actualizarEstadoVacio() {
        boolean vacio = db.clienteDao().contarClientes() == 0;
        tvClientesVacio.setVisibility(vacio ? View.VISIBLE : View.GONE);
        recyclerClientes.setVisibility(vacio ? View.GONE : View.VISIBLE);
    }

    /** Muestra el menú contextual con las opciones Editar / Eliminar. */
    private void mostrarMenuCliente(Cliente cliente, View vistaAncla) {
        PopupMenu popup = new PopupMenu(requireContext(), vistaAncla);
        popup.getMenu().add("Editar");
        popup.getMenu().add("Eliminar");

        popup.setOnMenuItemClickListener(item -> {
            String titulo = item.getTitle().toString();
            if (titulo.equals("Editar")) {
                mostrarDialogoCliente(cliente);
                return true;
            } else if (titulo.equals("Eliminar")) {
                confirmarEliminacionCliente(cliente);
                return true;
            }
            return false;
        });
        popup.show();
    }

    /** Muestra el diálogo personalizado para crear o editar un Cliente. */
    private void mostrarDialogoCliente(@Nullable Cliente clienteExistente) {
        View vistaDialogo = LayoutInflater.from(requireContext())
                .inflate(R.layout.dialog_cliente, null);

        TextView tvTitulo = vistaDialogo.findViewById(R.id.tvTituloDialogoCliente);
        EditText edtNombre = vistaDialogo.findViewById(R.id.edtNombre);
        EditText edtTelefono = vistaDialogo.findViewById(R.id.edtTelefono);
        EditText edtEmail = vistaDialogo.findViewById(R.id.edtEmail);
        EditText edtDireccion = vistaDialogo.findViewById(R.id.edtDireccion);
        EditText edtMunicipio = vistaDialogo.findViewById(R.id.edtMunicipio);
        EditText edtNotas = vistaDialogo.findViewById(R.id.edtNotas);

        boolean esEdicion = clienteExistente != null;
        tvTitulo.setText(esEdicion ? "Editar Cliente" : "Nuevo Cliente");

        if (esEdicion) {
            edtNombre.setText(clienteExistente.getNombre());
            edtTelefono.setText(clienteExistente.getTelefono());
            edtEmail.setText(clienteExistente.getEmail());
            edtDireccion.setText(clienteExistente.getDireccion());
            edtMunicipio.setText(clienteExistente.getMunicipio());
            edtNotas.setText(clienteExistente.getNotas());
        }

        AlertDialog dialogo = new AlertDialog.Builder(requireContext())
                .setView(vistaDialogo)
                .create();

        vistaDialogo.findViewById(R.id.btnCancelarCliente).setOnClickListener(v -> dialogo.dismiss());

        vistaDialogo.findViewById(R.id.btnGuardarCliente).setOnClickListener(v -> {
            String nombre = edtNombre.getText().toString().trim();
            if (nombre.isEmpty()) {
                edtNombre.setError("El nombre es obligatorio");
                return;
            }

            String telefono = edtTelefono.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String direccion = edtDireccion.getText().toString().trim();
            String municipio = edtMunicipio.getText().toString().trim();
            String notas = edtNotas.getText().toString().trim();

            if (esEdicion) {
                clienteExistente.setNombre(nombre);
                clienteExistente.setTelefono(telefono);
                clienteExistente.setEmail(email);
                clienteExistente.setDireccion(direccion);
                clienteExistente.setMunicipio(municipio);
                clienteExistente.setNotas(notas);
                db.clienteDao().actualizar(clienteExistente);
                Toast.makeText(requireContext(), "Cliente actualizado", Toast.LENGTH_SHORT).show();
            } else {
                Cliente nuevo = new Cliente(nombre, telefono, email, direccion, municipio, notas);
                db.clienteDao().insertar(nuevo);
                Toast.makeText(requireContext(), "Cliente registrado", Toast.LENGTH_SHORT).show();
            }

            dialogo.dismiss();
            filtrarClientes(edtBuscarCliente.getText().toString());
        });

        dialogo.show();
    }

    /** Muestra los datos completos del cliente, con accesos a Llamar y WhatsApp. */
    private void mostrarDetalleCliente(Cliente cliente) {
        View vistaDialogo = LayoutInflater.from(requireContext())
                .inflate(R.layout.dialog_cliente_detalle, null);

        ((TextView) vistaDialogo.findViewById(R.id.tvDetalleNombre)).setText(cliente.getNombre());
        setTextoODefecto(vistaDialogo.findViewById(R.id.tvDetalleTelefono), cliente.getTelefono());
        setTextoODefecto(vistaDialogo.findViewById(R.id.tvDetalleEmail), cliente.getEmail());
        setTextoODefecto(vistaDialogo.findViewById(R.id.tvDetalleDireccion), cliente.getDireccion());
        setTextoODefecto(vistaDialogo.findViewById(R.id.tvDetalleMunicipio), cliente.getMunicipio());
        setTextoODefecto(vistaDialogo.findViewById(R.id.tvDetalleNotas), cliente.getNotas());

        AlertDialog dialogo = new AlertDialog.Builder(requireContext())
                .setView(vistaDialogo)
                .create();

        vistaDialogo.findViewById(R.id.btnLlamar).setOnClickListener(v -> {
            String telefono = cliente.getTelefono();
            if (telefono == null || telefono.trim().isEmpty()) {
                Toast.makeText(requireContext(), "Este cliente no tiene teléfono registrado", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + telefono));
            startActivity(intent);
        });

        vistaDialogo.findViewById(R.id.btnWhatsApp).setOnClickListener(v -> {
            String telefono = cliente.getTelefono();
            if (telefono == null || telefono.trim().isEmpty()) {
                Toast.makeText(requireContext(), "Este cliente no tiene teléfono registrado", Toast.LENGTH_SHORT).show();
                return;
            }
            String soloDigitos = telefono.replaceAll("[^0-9]", "");
            if (soloDigitos.length() <= 8) {
                soloDigitos = "503" + soloDigitos;
            }
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("https://wa.me/" + soloDigitos));
            startActivity(intent);
        });

        vistaDialogo.findViewById(R.id.btnCerrarDetalle).setOnClickListener(v -> dialogo.dismiss());

        dialogo.show();
    }

    private void setTextoODefecto(TextView tv, String valor) {
        tv.setText((valor == null || valor.trim().isEmpty()) ? "—" : valor);
    }

    /** Confirma y, de aceptar, elimina al cliente junto con sus servicios asociados. */
    private void confirmarEliminacionCliente(Cliente cliente) {
        int totalServicios = db.servicioDao().listarPorCliente(cliente.getId()).size();

        String mensaje = "¿Deseas eliminar a \"" + cliente.getNombre() + "\"?";
        if (totalServicios > 0) {
            mensaje += "\n\nEsto también eliminará " + totalServicios +
                    " servicio(s) asociado(s) a este cliente.";
        }

        new AlertDialog.Builder(requireContext())
                .setTitle("Eliminar cliente")
                .setMessage(mensaje)
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    db.servicioDao().eliminarPorCliente(cliente.getId());
                    db.clienteDao().eliminar(cliente);
                    Toast.makeText(requireContext(), "Cliente eliminado", Toast.LENGTH_SHORT).show();
                    filtrarClientes(edtBuscarCliente.getText().toString());
                })
                .show();
    }
}
