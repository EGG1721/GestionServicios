package com.example.controlservicios.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.controlservicios.R;
import com.example.controlservicios.data.Servicio;

import java.util.List;
import java.util.Locale;

public class ServicioAdapter extends RecyclerView.Adapter<ServicioAdapter.ServicioViewHolder> {

    public interface OnServicioClickListener {
        void onClick(Servicio servicio);

        void onLongClick(Servicio servicio, View vistaAncla);
    }

    private List<Servicio> listaServicios;
    private final OnServicioClickListener listener;

    public ServicioAdapter(List<Servicio> listaServicios, OnServicioClickListener listener) {
        this.listaServicios = listaServicios;
        this.listener = listener;
    }

    public void actualizarLista(List<Servicio> nuevaLista) {
        this.listaServicios = nuevaLista;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ServicioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_servicio, parent, false);
        return new ServicioViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ServicioViewHolder holder, int position) {
        Servicio servicio = listaServicios.get(position);

        holder.tvCliente.setText(servicio.getClienteNombre());
        holder.tvTipo.setText(servicio.getTipoServicio());
        holder.tvMonto.setText(String.format(Locale.US, "$%.2f", servicio.getMontoTotal()));

        String descripcion = servicio.getDescripcion();
        if (descripcion == null || descripcion.trim().isEmpty()) {
            holder.tvDescripcion.setVisibility(View.GONE);
        } else {
            holder.tvDescripcion.setVisibility(View.VISIBLE);
            holder.tvDescripcion.setText(descripcion);
        }

        holder.tvEstado.setText(servicio.getEstado());
        switch (servicio.getEstado()) {
            case "Completado":
                holder.tvEstado.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.cs_green));
                break;
            case "En proceso":
                holder.tvEstado.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.cs_orange));
                break;
            default:
                holder.tvEstado.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.cs_text_secondary));
                break;
        }

        holder.tvFecha.setText(servicio.getFecha());

        holder.itemView.setOnClickListener(v -> listener.onClick(servicio));
        holder.itemView.setOnLongClickListener(v -> {
            listener.onLongClick(servicio, v);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return listaServicios.size();
    }

    static class ServicioViewHolder extends RecyclerView.ViewHolder {
        TextView tvCliente, tvTipo, tvMonto, tvDescripcion, tvEstado, tvFecha;

        ServicioViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCliente = itemView.findViewById(R.id.tvItemServicioCliente);
            tvTipo = itemView.findViewById(R.id.tvItemServicioTipo);
            tvMonto = itemView.findViewById(R.id.tvItemServicioMonto);
            tvDescripcion = itemView.findViewById(R.id.tvItemServicioDescripcion);
            tvEstado = itemView.findViewById(R.id.tvItemServicioEstado);
            tvFecha = itemView.findViewById(R.id.tvItemServicioFecha);
        }
    }
}
