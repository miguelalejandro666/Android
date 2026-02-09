package com.example.fragmentrecyclerdetalle;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class FragmentLista extends Fragment {

    private RecyclerView rv;

    public FragmentLista() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_lista, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        rv = view.findViewById(R.id.rvLista);

        String[] datos = {
                "Elemento 1","Elemento 2","Elemento 3","Elemento 4","Elemento 5",
                "Elemento 6","Elemento 7","Elemento 8","Elemento 9","Elemento 10",
                "Elemento 11","Elemento 12","Elemento 13","Elemento 14","Elemento 15"
        };

        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        AdaptadorLista adaptador = new AdaptadorLista(datos, new AdaptadorLista.OnItemClick() {
            @Override
            public void click(String item) {
                FragmentDetalle detalle = new FragmentDetalle();

                Bundle b = new Bundle();
                b.putString("texto", item);
                detalle.setArguments(b);

                ((MainActivity)getActivity()).mostrarFragment(detalle);
            }
        });

        rv.setAdapter(adaptador);
    }
}
