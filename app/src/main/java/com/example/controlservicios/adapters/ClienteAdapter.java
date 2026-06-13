package com.example.controlservicios.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.controlservicios.R;
import com.example.controlservicios.data.Cliente;

import java.util.List;

public class ClienteAdapter extends RecyclerView.Adapter<ClienteAdapter.ClienteViewHolder> {

    public interface OnClienteClickListener {
        void onClick(Cliente cliente);

        void onLongClick(Cliente cliente, View vistaAncla);
    }

    private List<Cliente> listaClientes;
    private final OnClienteClickListener listener;

    public ClienteAdapter(List<Cliente> listaClientes, OnClienteClickListener listener) {
        this.listaClientes = listaClientes;
        this.listener = listener;
    }

    public void actualizarLista(List<Cliente> nuevaLista) {
        this.listaClientes = nuevaLista;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ClienteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cliente, parent, false);
        return new ClienteViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ClienteViewHolder holder, int position) {
        Cliente cliente = listaClientes.get(position);

        holder.tvNombre.setText(cliente.getNombre());

        String telefono = cliente.getTelefono();
        holder.tvTelefono.setText((telefono == null || telefono.isEmpty()) ? "Sin teléfono" : telefono);

        String email = cliente.getEmail();
        if (email == null || email.isEmpty()) {
            holder.tvCorreo.setVisibility(View.GONE);
        } else {
            holder.tvCorreo.setVisibility(View.VISIBLE);
            holder.tvCorreo.setText(email);
        }

        String municipio = cliente.getMunicipio();
        if (municipio == null || municipio.isEmpty()) {
            holder.tvMunicipio.setVisibility(View.GONE);
        } else {
            holder.tvMunicipio.setVisibility(View.VISIBLE);
            holder.tvMunicipio.setText(municipio);
        }

        holder.itemView.setOnClickListener(v -> listener.onClick(cliente));
        holder.itemView.setOnLongClickListener(v -> {
            listener.onLongClick(cliente, v);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return listaClientes.size();
    }

    static class ClienteViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvTelefono, tvCorreo, tvMunicipio;

        ClienteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvItemClienteNombre);
            tvTelefono = itemView.findViewById(R.id.tvItemClienteTelefono);
            tvCorreo = itemView.findViewById(R.id.tvItemClienteCorreo);
            tvMunicipio = itemView.findViewById(R.id.tvItemClienteMunicipio);
        }
    }
}
