package com.example.tercerejerciciofragment;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView tvActivityData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvActivityData = findViewById(R.id.tvActivityData);

        //Mostrar el primer Fragment inicial
        mostrarFragment(new FragmentA());
    }

    public void mostrarFragment(Fragment fragment) {
        FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
        ft.replace(R.id.fragmentContainer, fragment);
        ft.addToBackStack(null);
        ft.commit();
    }

    //Metodo para recibir texto desde un fragment
    public void recibirTextoParaActivity(String texto) {
        String text = getString(R.string.activity_data) + texto;
        tvActivityData.setText(text);
    }
}
