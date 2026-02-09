package com.example.osmdroid3ejercicio;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import org.osmdroid.config.Configuration;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link MapaFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class MapaFragment extends Fragment {

    private static final String NOMBRE = "nombre";
    private static final String LAT = "lat";
    private static final String LON = "lon";

    public MapaFragment() {
        // Required empty public constructor
    }
    public static MapaFragment newInstance(GeoPunto p) {
        Bundle b = new Bundle();
        b.putString(NOMBRE, p.getNombre());
        b.putDouble(LAT, p.getLatitud());
        b.putDouble(LON, p.getLongitud());

        MapaFragment f = new MapaFragment();
        f.setArguments(b);
        return f;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_mapa, container, false);

        Configuration.getInstance()
                .setUserAgentValue(requireContext().getPackageName());

        MapView map = v.findViewById(R.id.map);

        Bundle args = getArguments();
        double lat = (args != null) ? args.getDouble(LAT) : 0.0;
        double lon = (args != null) ? args.getDouble(LON) : 0.0;

        GeoPoint punto = new GeoPoint(lat, lon);


        map.getController().setZoom(15.0);
        map.getController().setCenter(punto);

        Marker marker = new Marker(map);
        marker.setPosition(punto);
        marker.setTitle(getArguments().getString(NOMBRE));
        map.getOverlays().add(marker);

        return v;
    }
}