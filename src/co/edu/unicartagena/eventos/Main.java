package co.edu.unicartagena.eventos;

import co.edu.unicartagena.eventos.arbol.ArbolEventos;
import co.edu.unicartagena.eventos.grafo.GrafoEventos;

public class Main {

    public static void main(String[] args) {
        ejecutarDemostracionArbol();
        ejecutarDemostracionGrafo();
    }

    private static void ejecutarDemostracionArbol() {
        ArbolEventos arbolEventos = new ArbolEventos();

        System.out.println("");
        System.out.println("SISTEMA DE GESTIÓN DE EVENTOS - IMPLEMENTACIÓN CON ÁRBOL");
        System.out.println("");

        arbolEventos.crearEventoPrincipal(
                "E001",
                "Festival Universitario",
                "Evento principal organizado por la Universidad de Cartagena"
        );

        arbolEventos.agregarSubevento(
                "E001",
                "E002",
                "Conferencias",
                "Espacio académico con charlas y ponencias"
        );

        arbolEventos.agregarSubevento(
                "E001",
                "E003",
                "Actividades Deportivas",
                "Competencias deportivas entre estudiantes"
        );

        arbolEventos.agregarSubevento(
                "E002",
                "E004",
                "Charla de Java",
                "Presentación sobre estructuras de datos en Java"
        );

        arbolEventos.agregarSubevento(
                "E002",
                "E005",
                "Charla de Ciberseguridad",
                "Introducción a la seguridad informática"
        );

        System.out.println();
        arbolEventos.mostrarJerarquia();

        System.out.println();
        arbolEventos.consultarEvento("E004");

        System.out.println();
        arbolEventos.actualizarEvento(
                "E004",
                "Charla de Java Avanzado",
                "Presentación sobre árboles y grafos en Java"
        );

        System.out.println();
        arbolEventos.consultarEvento("E004");

        System.out.println();
        arbolEventos.recorridoPreorden();

        System.out.println();
        arbolEventos.recorridoPostorden();

        System.out.println();
        arbolEventos.eliminarEvento("E005");

        System.out.println();
        arbolEventos.mostrarJerarquia();
    }

    private static void ejecutarDemostracionGrafo() {
        GrafoEventos grafoEventos = new GrafoEventos();

        System.out.println();
        System.out.println("");
        System.out.println("SISTEMA DE GESTIÓN DE EVENTOS - IMPLEMENTACIÓN CON GRAFO");
        System.out.println("");

        grafoEventos.crearElemento("P001", "Neider Lizcano", "Participante");
        grafoEventos.crearElemento("P002", "Valentina Lizcano", "Participante");
        grafoEventos.crearElemento("P003", "Carlos Pérez", "Participante");

        grafoEventos.crearElemento("EV001", "Conferencia de Java", "Evento");
        grafoEventos.crearElemento("EV002", "Torneo de Fútbol", "Evento");
        grafoEventos.crearElemento("EV003", "Charla de Ciberseguridad", "Evento");

        grafoEventos.agregarRelacion("P001", "EV001");
        grafoEventos.agregarRelacion("P001", "EV002");
        grafoEventos.agregarRelacion("P002", "EV001");
        grafoEventos.agregarRelacion("P003", "EV002");
        grafoEventos.agregarRelacion("EV001", "EV003");

        System.out.println();
        grafoEventos.mostrarRelaciones();

        System.out.println();
        grafoEventos.consultarElemento("P001");

        System.out.println();
        grafoEventos.actualizarElemento("P003", "Carlos Ramírez", "Participante Invitado");

        System.out.println();
        grafoEventos.consultarElemento("P003");

        System.out.println();
        grafoEventos.recorridoBFS("P001");

        System.out.println();
        grafoEventos.recorridoDFS("P001");

        System.out.println();
        grafoEventos.eliminarRelacion("P001", "EV002");

        System.out.println();
        grafoEventos.eliminarElemento("EV003");

        System.out.println();
        grafoEventos.mostrarRelaciones();
    }
}