package com.example.controlservicios.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.PopupMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.controlservicios.R;
import com.example.controlservicios.adapters.ServicioAdapter;
import com.example.controlservicios.data.AppDatabase;
import com.example.controlservicios.data.Cliente;
import com.example.controlservicios.data.Servicio;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Pantalla de Servicios: lista, alta, edición y eliminación de la entidad
 * secundaria (Servicio), siempre asociada a un Cliente existente.
 */
public class ServiciosFragment extends Fragment {

    private static final String[] TIPOS_SERVICIO = {
            "Instalación", "Mantenimiento", "Reparación", "Diagnóstico", "Otro"
    };

    private static final String[] ESTADOS_SERVICIO = {
            "Pendiente", "En proceso", "Completado"
    };

    private AppDatabase db;
    private ServicioAdapter adapter;
    private RecyclerView recyclerServicios;
    private TextView tvServiciosVacio;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                              @Nullable Bundle savedInstanceState) {
        View vista = inflater.inflate(R.layout.fragment_servicios, container, false);

        db = AppDatabase.getInstancia(requireContext());

        recyclerServicios = vista.findViewById(R.id.recyclerServicios);
        tvServiciosVacio = vista.findViewById(R.id.tvServiciosVacio);
        FloatingActionButton fabAgregarServicio = vista.findViewById(R.id.fabAgregarServicio);

        recyclerServicios.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new ServicioAdapter(db.servicioDao().listar(), new ServicioAdapter.OnServicioClickListener() {
            @Override
            public void onClick(Servicio servicio) {
                mostrarDialogoServicio(servicio);
            }

            @Override
            public void onLongClick(Servicio servicio, View vistaAncla) {
                mostrarMenuServicio(servicio, vistaAncla);
            }
        });
        recyclerServicios.setAdapter(adapter);

        actualizarLista();

        fabAgregarServicio.setOnClickListener(v -> {
            if (db.clienteDao().contarClientes() == 0) {
                new AlertDialog.Builder(requireContext())
                        .setTitle("No hay clientes registrados")
                        .setMessage("Debe registrar al menos un cliente antes de poder agregar un servicio.")
                        .setPositiveButton("Entendido", null)
                        .show();
            } else {
                mostrarDialogoServicio(null);
            }
        });

        return vista;
    }

    @Override
    public void onResume() {
        super.onResume();
        actualizarLista();
    }

    private void actualizarLista() {
        List<Servicio> lista = db.servicioDao().listar();
        adapter.actualizarLista(lista);

        boolean vacio = lista.isEmpty();
        tvServiciosVacio.setVisibility(vacio ? View.VISIBLE : View.GONE);
        recyclerServicios.setVisibility(vacio ? View.GONE : View.VISIBLE);
    }

    private void mostrarMenuServicio(Servicio servicio, View vistaAncla) {
        PopupMenu popup = new PopupMenu(requireContext(), vistaAncla);
        popup.getMenu().add("Editar");
        popup.getMenu().add("Eliminar");

        popup.setOnMenuItemClickListener(item -> {
            String titulo = item.getTitle().toString();
            if (titulo.equals("Editar")) {
                mostrarDialogoServicio(servicio);
                return true;
            } else if (titulo.equals("Eliminar")) {
                intentarEliminarServicio(servicio);
                return true;
            }
            return false;
        });
        popup.show();
    }

    /** Muestra el diálogo personalizado para crear o editar un Servicio. */
    private void mostrarDialogoServicio(@Nullable Servicio servicioExistente) {
        View vistaDialogo = LayoutInflater.from(requireContext())
                .inflate(R.layout.dialog_servicio, null);

        TextView tvTitulo = vistaDialogo.findViewById(R.id.tvTituloDialogoServicio);
        Spinner spinnerCliente = vistaDialogo.findViewById(R.id.spinnerCliente);
        Spinner spinnerTipoServicio = vistaDialogo.findViewById(R.id.spinnerTipoServicio);
        Spinner spinnerEstado = vistaDialogo.findViewById(R.id.spinnerEstado);
        EditText edtDescripcion = vistaDialogo.findViewById(R.id.edtDescripcion);
        EditText edtManoObra = vistaDialogo.findViewById(R.id.edtManoObra);
        EditText edtMateriales = vistaDialogo.findViewById(R.id.edtMateriales);

        boolean esEdicion = servicioExistente != null;
        tvTitulo.setText(esEdicion ? "Editar Servicio" : "Nuevo Servicio");

        // Spinner de clientes
        List<Cliente> clientes = db.clienteDao().listar();
        List<String> nombresClientes = new ArrayList<>();
        for (Cliente c : clientes) {
            nombresClientes.add(c.getNombre());
        }
        ArrayAdapter<String> adapterClientes = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, nombresClientes);
        adapterClientes.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCliente.setAdapter(adapterClientes);

        // Spinner de tipo de servicio
        ArrayAdapter<String> adapterTipo = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, TIPOS_SERVICIO);
        adapterTipo.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTipoServicio.setAdapter(adapterTipo);

        // Spinner de estado
        ArrayAdapter<String> adapterEstado = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, ESTADOS_SERVICIO);
        adapterEstado.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEstado.setAdapter(adapterEstado);

        if (esEdicion) {
            int posicionCliente = clientes.indexOf(buscarClientePorId(clientes, servicioExistente.getClienteId()));
            if (posicionCliente >= 0) {
                spinnerCliente.setSelection(posicionCliente);
            }

            int posicionTipo = indexOf(TIPOS_SERVICIO, servicioExistente.getTipoServicio());
            spinnerTipoServicio.setSelection(Math.max(posicionTipo, 0));

            int posicionEstado = indexOf(ESTADOS_SERVICIO, servicioExistente.getEstado());
            spinnerEstado.setSelection(Math.max(posicionEstado, 0));

            edtDescripcion.setText(servicioExistente.getDescripcion());
            edtManoObra.setText(formatearMonto(servicioExistente.getManoObra()));
            edtMateriales.setText(formatearMonto(servicioExistente.getMateriales()));
        } else {
            // Por defecto, "Pendiente" para un servicio nuevo.
            spinnerEstado.setSelection(0);
        }

        AlertDialog dialogo = new AlertDialog.Builder(requireContext())
                .setView(vistaDialogo)
                .create();

        vistaDialogo.findViewById(R.id.btnCancelarServicio).setOnClickListener(v -> dialogo.dismiss());

        vistaDialogo.findViewById(R.id.btnGuardarServicio).setOnClickListener(v -> {
            if (clientes.isEmpty()) {
                Toast.makeText(requireContext(), "Debe registrar al menos un cliente", Toast.LENGTH_SHORT).show();
                return;
            }

            int posicionCliente = spinnerCliente.getSelectedItemPosition();
            Cliente clienteSeleccionado = clientes.get(posicionCliente);

            String tipoServicio = (String) spinnerTipoServicio.getSelectedItem();
            String estado = (String) spinnerEstado.getSelectedItem();
            String descripcion = edtDescripcion.getText().toString().trim();

            double manoObra = parsearMonto(edtManoObra.getText().toString());
            double materiales = parsearMonto(edtMateriales.getText().toString());

            if (esEdicion) {
                servicioExistente.setClienteId(clienteSeleccionado.getId());
                servicioExistente.setClienteNombre(clienteSeleccionado.getNombre());
                servicioExistente.setTipoServicio(tipoServicio);
                servicioExistente.setEstado(estado);
                servicioExistente.setDescripcion(descripcion);
                servicioExistente.setManoObra(manoObra);
                servicioExistente.setMateriales(materiales);
                db.servicioDao().actualizar(servicioExistente);
                Toast.makeText(requireContext(), "Servicio actualizado", Toast.LENGTH_SHORT).show();
            } else {
                String fechaActual = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                        .format(new Date());
                Servicio nuevo = new Servicio(clienteSeleccionado.getId(), clienteSeleccionado.getNombre(),
                        tipoServicio, estado, descripcion, manoObra, materiales, fechaActual);
                db.servicioDao().insertar(nuevo);
                Toast.makeText(requireContext(), "Servicio registrado", Toast.LENGTH_SHORT).show();
            }

            dialogo.dismiss();
            actualizarLista();
        });

        dialogo.show();
    }

    /**
     * La eliminación solo está permitida si el servicio no ha iniciado un
     * proceso de negocio (estado distinto de "En proceso").
     */
    private void intentarEliminarServicio(Servicio servicio) {
        if ("En proceso".equals(servicio.getEstado())) {
            new AlertDialog.Builder(requireContext())
                    .setTitle("Eliminar servicio")
                    .setMessage("No se puede eliminar un servicio en proceso")
                    .setPositiveButton("Cerrar", null)
                    .show();
            return;
        }

        String mensaje = "Tipo: " + servicio.getTipoServicio() + "\n" +
                "Descripción: " + (servicio.getDescripcion() == null || servicio.getDescripcion().isEmpty()
                ? "—" : servicio.getDescripcion()) + "\n" +
                "Estado: " + servicio.getEstado() + "\n" +
                "Cliente: " + servicio.getClienteNombre() + "?";

        new AlertDialog.Builder(requireContext())
                .setTitle("Eliminar servicio")
                .setMessage(mensaje)
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    db.servicioDao().eliminar(servicio);
                    Toast.makeText(requireContext(), "Servicio eliminado", Toast.LENGTH_SHORT).show();
                    actualizarLista();
                })
                .show();
    }

    @Nullable
    private Cliente buscarClientePorId(List<Cliente> clientes, int id) {
        for (Cliente c : clientes) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    private int indexOf(String[] arreglo, String valor) {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i].equals(valor)) {
                return i;
            }
        }
        return -1;
    }

    private String formatearMonto(double monto) {
        if (monto == 0) {
            return "";
        }
        if (monto == Math.floor(monto)) {
            return String.valueOf((long) monto);
        }
        return String.valueOf(monto);
    }

    private double parsearMonto(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            return 0;
        }
        try {
            return Double.parseDouble(texto.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
