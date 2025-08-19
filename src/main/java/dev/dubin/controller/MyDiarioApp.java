package dev.dubin.controller;

import dev.dubin.model.DiarioServicio;
import dev.dubin.model.Emocion;
import dev.dubin.model.Momento;
import dev.dubin.view.ConsoleView;

public class MyDiarioApp {
    private static DiarioServicio diarioServicio = new DiarioServicio();
    private static ConsoleView view = new ConsoleView();

    public static void main(String[] args) {
        
        diarioServicio.agregarMomento(new Momento("Cumpleaños", "Fui a una fiesta", Emocion.ALEGRIA, java.time.LocalDate.now()));

        view.mostrarMensaje("Listado de momentos vividos:");
        view.mostrarMomentos(diarioServicio.obtenerTodosLosMomentos());
}
}
