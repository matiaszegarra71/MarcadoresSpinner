package com.example.marcadoresspinner;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

public class ProvinciasViewModel extends ViewModel {

    private final MutableLiveData<List<Provincia>> provinciasSeleccionadas = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<Boolean> dibujarPoligono = new MutableLiveData<>(false);

    public LiveData<List<Provincia>> getProvinciasSeleccionadas() {
        return provinciasSeleccionadas;
    }

    public LiveData<Boolean> getDibujarPoligono() {
        return dibujarPoligono;
    }

    public void agregarProvincia(Provincia provincia) {
        List<Provincia> listaActual = provinciasSeleccionadas.getValue();
        if (listaActual == null) listaActual = new ArrayList<>();
        listaActual.add(provincia);
        provinciasSeleccionadas.setValue(listaActual);
    }

    public void setDibujarPoligono(boolean valor) {
        dibujarPoligono.setValue(valor);
    }
}
