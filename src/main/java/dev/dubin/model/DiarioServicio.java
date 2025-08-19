package dev.dubin.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DiarioServicio {
    private List<Momento> momentos;

    public DiarioServicio() {
        this.momentos = new ArrayList<>();
    }

    public void agregarMomento(Momento momento) {
        momentos.add(momento);
    }
    public List<Momento> obtenerTodosLosMomentos() {
        return new ArrayList<>(momentos);
    }

    public List<Momento> filtrarPorFecha(LocalDate fecha) {
        return momentos.stream()
        .filter(momento -> momento.getFechaMomento().equals(fecha))
        .collect(Collectors.toList());
}
}
