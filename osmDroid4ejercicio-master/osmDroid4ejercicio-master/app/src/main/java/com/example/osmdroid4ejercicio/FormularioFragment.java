package com.example.osmdroid4ejercicio;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;


public class FormularioFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inf,
            @Nullable ViewGroup c,
            @Nullable Bundle b) {

        View v = inf.inflate(R.layout.fragment_formulario, c, false);

        EditText n = v.findViewById(R.id.edtNombre);
        EditText la = v.findViewById(R.id.edtLat);
        EditText lo = v.findViewById(R.id.edtLon);

        v.findViewById(R.id.btnGuardar).setOnClickListener(btn -> {
            GeoRepositorio.puntos.add(
                    new GeoPunto(
                            n.getText().toString(),
                            Double.parseDouble(la.getText().toString()),
                            Double.parseDouble(lo.getText().toString())
                    )
            );
            ((MainActivity) requireActivity()).volverALista();
        });

        return v;
    }
}
