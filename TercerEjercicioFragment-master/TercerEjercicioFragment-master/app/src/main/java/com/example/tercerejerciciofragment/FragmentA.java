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

public class FragmentA extends Fragment {

    private EditText etA;
    private TextView tvA;

    public FragmentA() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_a, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        etA = view.findViewById(R.id.etA);
        tvA = view.findViewById(R.id.tvA);
        Button btnToB = view.findViewById(R.id.btnAtoB);
        Button btnToActivity = view.findViewById(R.id.btnAtoActivity);

        //Mostrar texto recibido desde B (si lo hay)
        if (getArguments() != null) {
            String recibido = getArguments().getString("texto", "");
            tvA.setText(recibido);
        }

        btnToB.setOnClickListener(v -> {
            String txt = etA.getText().toString().trim();
            if (TextUtils.isEmpty(txt)) txt = "(vacío)";

            FragmentB fragmentB = new FragmentB();
            Bundle b = new Bundle();
            b.putString("texto", txt);
            fragmentB.setArguments(b);

            ((MainActivity)getActivity()).mostrarFragment(fragmentB);
        });

        btnToActivity.setOnClickListener(v -> {
            String txt = etA.getText().toString().trim();
            if (TextUtils.isEmpty(txt)) txt = "(vacío)";

            ((MainActivity)getActivity()).recibirTextoParaActivity(txt);
        });
    }
}
