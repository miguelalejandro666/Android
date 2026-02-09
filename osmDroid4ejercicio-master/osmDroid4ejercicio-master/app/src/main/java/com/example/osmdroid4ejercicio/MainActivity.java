package com.example.osmdroid4ejercicio;

import android.os.Bundle;
import android.preference.PreferenceManager;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import org.osmdroid.config.Configuration;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        Configuration.getInstance().load(
                this,
                PreferenceManager.getDefaultSharedPreferences(this)
        );

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.contenedor), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        if (savedInstanceState == null) {
            cargar(new ListaFragment(), false);
        }

    }

    private void cargar(Fragment f, boolean back) {
        var tx = getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.contenedor, f);
        if (back) tx.addToBackStack(null);
        tx.commit();
    }

    public void abrirFormulario() {
        cargar(new FormularioFragment(), true);
    }

    public void volverALista() {
        getSupportFragmentManager().popBackStack();
    }

    public void abrirMapaDosPuntos(GeoPunto a, GeoPunto b) {
        cargar(MapaFragment.newInstance(a, b), true);
    }



}