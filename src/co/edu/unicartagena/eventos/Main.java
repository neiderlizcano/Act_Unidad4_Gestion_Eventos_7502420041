package co.edu.unicartagena.eventos;

import co.edu.unicartagena.eventos.arbol.ArbolEventos;

public class Main {

    public static void main(String[] args) {

        ArbolEventos arbolEventos = new ArbolEventos();

        System.out.println("SISTEMA DE GESTIÓN DE EVENTOS - IMPLEMENTACIÓN CON ÁRBOL");
        System.out.println("---------------------------------------------------------");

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
}