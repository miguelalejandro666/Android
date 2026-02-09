package com.example.osmdroid4ejercicio;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.BoundingBox;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

import java.util.Arrays;


public class MapaFragment extends Fragment {

    private static final String LAT1 = "lat1";
    private static final String LON1 = "lon1";
    private static final String LAT2 = "lat2";
    private static final String LON2 = "lon2";
    private static final String N1 = "n1";
    private static final String N2 = "n2";

    private MapView map;

    public static MapaFragment newInstance(GeoPunto a, GeoPunto b) {
        Bundle args = new Bundle();
        args.putDouble(LAT1, a.getLat());
        args.putDouble(LON1, a.getLon());
        args.putDouble(LAT2, b.getLat());
        args.putDouble(LON2, b.getLon());
        args.putString(N1, a.getNombre());
        args.putString(N2, b.getNombre());

        MapaFragment f = new MapaFragment();
        f.setArguments(args);
        return f;
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_mapa, container, false);

        map = v.findViewById(R.id.map);
        map.setTileSource(TileSourceFactory.MAPNIK);
        map.setMultiTouchControls(true);

        map.setVerticalMapRepetitionEnabled(false);
        map.setHorizontalMapRepetitionEnabled(false);


        // CONFIGURACIÓN OBLIGATORIA DE OSMdroid
        Configuration.getInstance()
                .setUserAgentValue(requireContext().getPackageName());

        Bundle args = getArguments();

        double lat1 = (args != null) ? args.getDouble(LAT1) : 0.0;
        double lon1 = (args != null) ? args.getDouble(LON1) : 0.0;
        double lat2 = (args != null) ? args.getDouble(LAT2) : 0.0;
        double lon2 = (args != null) ? args.getDouble(LON2) : 0.0;

        GeoPoint p1 = new GeoPoint(lat1, lon1);
        GeoPoint p2 = new GeoPoint(lat2, lon2);

        // MARCADORES
        Marker m1 = new Marker(map);
        m1.setPosition(p1);
        m1.setTitle(args != null ? args.getString(N1) : "Punto 1");

        Marker m2 = new Marker(map);
        m2.setPosition(p2);
        m2.setTitle(args != null ? args.getString(N2) : "Punto 2");

        map.getOverlays().add(m1);
        map.getOverlays().add(m2);

        BoundingBox box = BoundingBox.fromGeoPoints(Arrays.asList(p1, p2));

        double latSpan = Math.abs(p1.getLatitude() - p2.getLatitude());
        double lonSpan = Math.abs(p1.getLongitude() - p2.getLongitude());

        latSpan *= 0.1;
        lonSpan *= 0.1;

        GeoPoint center = new GeoPoint(
                (p1.getLatitude() + p2.getLatitude()) / 2,
                (p1.getLongitude() + p2.getLongitude()) / 2
        );

        double finalLatSpan = latSpan;
        double finalLonSpan = lonSpan;
        map.post(() -> {
            map.getController().setCenter(center);
            map.getController().zoomToSpan(finalLatSpan, finalLonSpan);
        });



        return v;
    }

    @Override
    public void onResume() {
        super.onResume();
        map.onResume();
    }

    @Override
    public void onPause() {
        map.onPause();
        super.onPause();
    }


}
