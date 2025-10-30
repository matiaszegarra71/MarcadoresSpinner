package com.example.marcadoresspinner;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.AdapterView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import java.util.ArrayList;
import java.util.List;

public class SpinnerFragment extends Fragment {

    private Spinner spinnerProvincias;
    private Button btnDibujar;
    private ProvinciasViewModel viewModel;
    private ArrayAdapter<Provincia> adapter;
    private List<Provincia> listaProvincias;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_spinner, container, false);

        spinnerProvincias = view.findViewById(R.id.spinnerProvincias);
        btnDibujar = view.findViewById(R.id.btnDibujar);

        viewModel = new ViewModelProvider(requireActivity()).get(ProvinciasViewModel.class);


        listaProvincias = new ArrayList<>();
        cargarProvincias();


        adapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, listaProvincias);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerProvincias.setAdapter(adapter);


        spinnerProvincias.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position >= 0 && position < listaProvincias.size()) {
                    Provincia seleccionada = listaProvincias.get(position);
                    viewModel.agregarProvincia(seleccionada);
                    listaProvincias.remove(position);
                    adapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        btnDibujar.setOnClickListener(v -> viewModel.setDibujarPoligono(true));

        return view;
    }

    private void cargarProvincias() {
        listaProvincias.add(new Provincia("Andrés Ibáñez", -17.7833, -63.1821));
        listaProvincias.add(new Provincia("Warnes", -17.5083, -63.1667));
        listaProvincias.add(new Provincia("Ichilo", -17.4333, -63.3833));
        listaProvincias.add(new Provincia("Sara", -17.7667, -63.4667));
        listaProvincias.add(new Provincia("Obispo Santistevan", -17.4167, -63.2500));
        listaProvincias.add(new Provincia("Chiquitos", -17.7833, -60.7500));
        listaProvincias.add(new Provincia("Velasco", -16.3167, -60.9667));
        listaProvincias.add(new Provincia("Ángel Sandoval", -16.3667, -59.9167));
        listaProvincias.add(new Provincia("Germán Busch", -18.3667, -57.8333));
        listaProvincias.add(new Provincia("Cordillera", -18.5833, -63.3667));
        listaProvincias.add(new Provincia("Florida", -18.1667, -63.8500));
        listaProvincias.add(new Provincia("Vallegrande", -18.4900, -64.1000));
        listaProvincias.add(new Provincia("Caballero", -18.8333, -64.2000));
        listaProvincias.add(new Provincia("Ñuflo de Chávez", -16.9333, -61.9167));
        listaProvincias.add(new Provincia("Guarayos", -15.6667, -63.0833));
    }
}
