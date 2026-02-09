package com.example.fragmentrecyclerdetalle;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentDetalle extends Fragment {

    public FragmentDetalle() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_detalle, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView tv = view.findViewById(R.id.tvDetalle);
        Button btn = view.findViewById(R.id.btnVolver);

        // Recibir texto
        if (getArguments() != null)
            tv.setText(getArguments().getString("texto", "(sin texto)"));

        // Volver atrás
        btn.setOnClickListener(v -> getActivity().onBackPressed());
    }
}