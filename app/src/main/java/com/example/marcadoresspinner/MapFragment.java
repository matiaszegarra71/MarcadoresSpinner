package com.example.marcadoresspinner;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolygonOptions;

import java.util.ArrayList;
import java.util.List;

public class MapFragment extends Fragment implements OnMapReadyCallback {

    private GoogleMap googleMap;
    private ProvinciasViewModel viewModel;
    private final List<LatLng> puntosSeleccionados = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_map, container, false);

        SupportMapFragment mapFragment = (SupportMapFragment)
                getChildFragmentManager().findFragmentById(R.id.mapView);

        if (mapFragment == null) {
            mapFragment = new SupportMapFragment();
            getChildFragmentManager().beginTransaction()
                    .replace(R.id.mapView, mapFragment)
                    .commit();
        }

        mapFragment.getMapAsync(this);
        return view;
    }

    @Override
    public void onMapReady(@NonNull GoogleMap map) {
        this.googleMap = map;

        LatLng santaCruz = new LatLng(-17.7833, -63.1821);
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(santaCruz, 7));

        viewModel = new ViewModelProvider(requireActivity()).get(ProvinciasViewModel.class);

        viewModel.getProvinciasSeleccionadas().observe(getViewLifecycleOwner(), provincias -> {
            googleMap.clear();
            puntosSeleccionados.clear();

            for (Provincia p : provincias) {
                LatLng pos = new LatLng(p.getLatitud(), p.getLongitud());
                puntosSeleccionados.add(pos);
                googleMap.addMarker(new MarkerOptions()
                        .position(pos)
                        .title(p.getNombre()));
            }
        });

        viewModel.getDibujarPoligono().observe(getViewLifecycleOwner(), dibujar -> {
            if (dibujar && !puntosSeleccionados.isEmpty()) {
                googleMap.addPolygon(new PolygonOptions()
                        .addAll(puntosSeleccionados)
                        .fillColor(0x5500FF00)   // Verde semitransparente
                        .strokeColor(0xFF00AA00)
                        .strokeWidth(5));
            }
        });
    }
}
