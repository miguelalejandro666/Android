package com.example.osmdroid3ejercicio;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;


public class FormularioFragment extends Fragment {


    public FormularioFragment() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_formulario, container, false);

        EditText n = v.findViewById(R.id.edtNombre);
        EditText lat = v.findViewById(R.id.edtLat);
        EditText lon = v.findViewById(R.id.edtLon);

        v.findViewById(R.id.btnGuardar).setOnClickListener(b -> {
            GeoPunto p = new GeoPunto(
                    n.getText().toString(),
                    Double.parseDouble(lat.getText().toString()),
                    Double.parseDouble(lon.getText().toString())
            );

            ((MainActivity) requireActivity()).guardarYMostrar(p);
        });

        return v;
    }
}