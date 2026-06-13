package com.example.controlservicios.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.controlservicios.MainActivity;
import com.example.controlservicios.R;
import com.example.controlservicios.data.AppDatabase;

import java.util.Locale;

/**
 * Pantalla principal (Dashboard) de la aplicación.
 * Muestra un resumen de clientes, servicios pendientes e ingresos totales,
 * además de accesos rápidos a las demás secciones.
 */
public class HomeFragment extends Fragment {

    private AppDatabase db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                              @Nullable Bundle savedInstanceState) {
        View vista = inflater.inflate(R.layout.fragment_home, container, false);

        db = AppDatabase.getInstancia(requireContext());

        TextView tvTotalClientes = vista.findViewById(R.id.tvTotalClientes);
        TextView tvServiciosPendientes = vista.findViewById(R.id.tvServiciosPendientes);
        TextView tvIngresosTotales = vista.findViewById(R.id.tvIngresosTotales);

        int totalClientes = db.clienteDao().contarClientes();
        int totalPendientes = db.servicioDao().contarPendientes();
        double ingresos = db.servicioDao().calcularIngresos();

        tvTotalClientes.setText(String.valueOf(totalClientes));
        tvServiciosPendientes.setText(String.valueOf(totalPendientes));
        tvIngresosTotales.setText(String.format(Locale.US, "$%.2f", ingresos));

        // Accesos rápidos: cambian la pestaña seleccionada en la navegación inferior
        vista.findViewById(R.id.btnAccesoClientes).setOnClickListener(v ->
                irATab(R.id.nav_clientes));

        vista.findViewById(R.id.btnAccesoServicios).setOnClickListener(v ->
                irATab(R.id.nav_servicios));

        vista.findViewById(R.id.btnAccesoPresupuesto).setOnClickListener(v ->
                irATab(R.id.nav_presupuesto));

        vista.findViewById(R.id.btnAccesoAgenda).setOnClickListener(v ->
                irATab(R.id.nav_agenda));

        return vista;
    }

    @Override
    public void onResume() {
        super.onResume();
        // Refresca los valores cada vez que el usuario regresa al Dashboard,
        // ya que los datos pudieron cambiar en Clientes o Servicios.
        if (getView() != null) {
            TextView tvTotalClientes = getView().findViewById(R.id.tvTotalClientes);
            TextView tvServiciosPendientes = getView().findViewById(R.id.tvServiciosPendientes);
            TextView tvIngresosTotales = getView().findViewById(R.id.tvIngresosTotales);

            tvTotalClientes.setText(String.valueOf(db.clienteDao().contarClientes()));
            tvServiciosPendientes.setText(String.valueOf(db.servicioDao().contarPendientes()));
            tvIngresosTotales.setText(String.format(Locale.US, "$%.2f", db.servicioDao().calcularIngresos()));
        }
    }

    private void irATab(int itemId) {
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).irATab(itemId);
        }
    }
}
