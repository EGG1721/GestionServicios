package com.example.controlservicios;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;

import com.example.controlservicios.fragments.ClientesFragment;
import com.example.controlservicios.fragments.HomeFragment;
import com.example.controlservicios.fragments.PlaceholderFragment;
import com.example.controlservicios.fragments.ServiciosFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.toolbar);
        bottomNavigation = findViewById(R.id.bottomNavigation);

        bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_inicio) {
                cargarFragmento(new HomeFragment(), "Dashboard");
                return true;
            } else if (id == R.id.nav_clientes) {
                cargarFragmento(new ClientesFragment(), "Clientes");
                return true;
            } else if (id == R.id.nav_servicios) {
                cargarFragmento(new ServiciosFragment(), "Servicios");
                return true;
            } else if (id == R.id.nav_presupuesto) {
                cargarFragmento(PlaceholderFragment.nuevaInstancia("Presupuesto"), "Presupuesto");
                return true;
            } else if (id == R.id.nav_agenda) {
                cargarFragmento(PlaceholderFragment.nuevaInstancia("Agenda"), "Agenda");
                return true;
            }
            return false;
        });

        if (savedInstanceState == null) {
            bottomNavigation.setSelectedItemId(R.id.nav_inicio);
        }
    }

    private void cargarFragmento(Fragment fragment, String titulo) {
        toolbar.setTitle(titulo);
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }

    /**
     * Permite que otros fragmentos (por ejemplo, los accesos rápidos del Dashboard)
     * cambien la pestaña seleccionada de la barra de navegación inferior.
     */
    public void irATab(int itemId) {
        bottomNavigation.setSelectedItemId(itemId);
    }
}
