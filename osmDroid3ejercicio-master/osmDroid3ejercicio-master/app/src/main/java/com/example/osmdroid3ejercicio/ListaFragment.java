package com.example.osmdroid3ejercicio;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ListaFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ListaFragment extends Fragment {



    public ListaFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_lista, container, false);

        ListView list = v.findViewById(R.id.lista);
        Button btn = v.findViewById(R.id.btnFormulario);

        ArrayAdapter<GeoPunto> adapter =
                new ArrayAdapter<>(requireContext(),
                        android.R.layout.simple_list_item_1,
                        GeoRepositorio.puntos);

        list.setAdapter(adapter);

        list.setOnItemClickListener((p, view, pos, id) -> {
            GeoPunto geo = GeoRepositorio.puntos.get(pos);
            ((MainActivity) requireActivity()).abrirMapa(geo);
        });

        btn.setOnClickListener(vw ->
                ((MainActivity) requireActivity()).abrirFormulario()
        );

        return v;
    }
}