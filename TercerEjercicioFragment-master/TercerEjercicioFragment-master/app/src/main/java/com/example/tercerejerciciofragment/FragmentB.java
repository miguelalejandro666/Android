package com.example.tercerejerciciofragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentB extends Fragment {

    private EditText etB;
    private TextView tvB;

    public FragmentB() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_b, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        etB = view.findViewById(R.id.etB);
        tvB = view.findViewById(R.id.tvB);
        Button btnToA = view.findViewById(R.id.btnBtoA);
        Button btnToActivity = view.findViewById(R.id.btnBtoActivity);

        // Mostrar texto que venga desde Fragment A
        if (getArguments() != null) {
            String recibido = getArguments().getString("texto", "");
            tvB.setText(recibido);
        }

        btnToA.setOnClickListener(v -> {
            String txt = etB.getText().toString().trim();
            if (TextUtils.isEmpty(txt)) txt = "(vacío)";

            FragmentA fragmentA = new FragmentA();
            Bundle b = new Bundle();
            b.putString("texto", txt);
            fragmentA.setArguments(b);

            ((MainActivity)getActivity()).mostrarFragment(fragmentA);
        });

        btnToActivity.setOnClickListener(v -> {
            String txt = etB.getText().toString().trim();
            if (TextUtils.isEmpty(txt)) txt = "(vacío)";

            ((MainActivity)getActivity()).recibirTextoParaActivity(txt);
        });
    }
}
