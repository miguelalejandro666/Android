package com.example.osmdroid4ejercicio;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListView;
import android.widget.TextView;

public class ListaFragment extends Fragment {

    private Button btnMapa;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inf,
            @Nullable ViewGroup c,
            @Nullable Bundle b) {

        View v = inf.inflate(R.layout.fragment_lista, c, false);

        ListView list = v.findViewById(R.id.lista);
        btnMapa = v.findViewById(R.id.btnMapa);
        Button btnForm = v.findViewById(R.id.btnFormulario);

        list.setAdapter(new BaseAdapter() {

            @Override public int getCount() {
                return GeoRepositorio.puntos.size();
            }

            @Override public Object getItem(int i) {
                return GeoRepositorio.puntos.get(i);
            }

            @Override public long getItemId(int i) { return i; }

            @Override
            public View getView(int i, View v, ViewGroup p) {
                if (v == null)
                    v = inf.inflate(R.layout.item_punto, p, false);

                GeoPunto punto = GeoRepositorio.puntos.get(i);

                TextView txt = v.findViewById(R.id.txtNombre);
                CheckBox chk = v.findViewById(R.id.chk);

                txt.setText(punto.getNombre());
                chk.setOnCheckedChangeListener(null);
                chk.setChecked(punto.isSeleccionado());

                chk.setOnCheckedChangeListener((b1, checked) -> {
                    if (checked && GeoRepositorio.getSeleccionados().size() >= 2) {
                        chk.setChecked(false);
                        return;
                    }
                    punto.setSeleccionado(checked);
                    actualizarBoton();
                });

                return v;
            }
        });

        btnForm.setOnClickListener(vw ->
                ((MainActivity) requireActivity()).abrirFormulario());

        btnMapa.setOnClickListener(vw -> {
            var sel = GeoRepositorio.getSeleccionados();
            ((MainActivity) requireActivity())
                    .abrirMapaDosPuntos(sel.get(0), sel.get(1));
        });

        actualizarBoton();
        return v;
    }

    private void actualizarBoton() {
        btnMapa.setEnabled(GeoRepositorio.getSeleccionados().size() == 2);
    }
}
