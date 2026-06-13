package com.example.controlservicios.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.controlservicios.R;

/**
 * Fragmento simple usado para las secciones "Presupuesto" y "Agenda",
 * que aún no forman parte del alcance de esta evaluación práctica.
 */
public class PlaceholderFragment extends Fragment {

    private static final String ARG_TITULO = "titulo";

    public static PlaceholderFragment nuevaInstancia(String titulo) {
        PlaceholderFragment fragment = new PlaceholderFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TITULO, titulo);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                              @Nullable Bundle savedInstanceState) {
        View vista = inflater.inflate(R.layout.fragment_placeholder, container, false);

        String titulo = "";
        if (getArguments() != null) {
            titulo = getArguments().getString(ARG_TITULO, "");
        }

        TextViewSetter(vista, titulo);
        return vista;
    }

    private void TextViewSetter(View vista, String titulo) {
        ((android.widget.TextView) vista.findViewById(R.id.tvPlaceholderTitulo)).setText(titulo);
    }
}
