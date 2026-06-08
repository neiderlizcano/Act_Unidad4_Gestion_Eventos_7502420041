package co.edu.unicartagena.eventos.menu;

import co.edu.unicartagena.eventos.arbol.ArbolEventos;
import co.edu.unicartagena.eventos.grafo.GrafoEventos;

import java.util.Scanner;

public class MenuPrincipal {

    private final Scanner scanner;
    private final ArbolEventos arbolEventos;
    private final GrafoEventos grafoEventos;

    public MenuPrincipal() {
        scanner = new Scanner(System.in);
        arbolEventos = new ArbolEventos();
        grafoEventos = new GrafoEventos();
    }

    public void iniciar() {
        int opcion;

        do {
            System.out.println();
            System.out.println("");
            System.out.println(" SISTEMA DE GESTIÓN DE EVENTOS - ÁRBOLES Y GRAFOS");
            System.out.println("");
            System.out.println("1. Gestionar eventos con Árbol");
            System.out.println("2. Gestionar relaciones con Grafo");
            System.out.println("3. Cargar datos de prueba");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    menuArbol();
                    break;
                case 2:
                    menuGrafo();
                    break;
                case 3:
                    cargarDatosDePrueba();
                    break;
                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while (opcion != 4);
    }

    private void menuArbol() {
        int opcion;

        do {
            System.out.println();
            System.out.println(" MENÚ ÁRBOL DE EVENTOS ");
            System.out.println("1. Crear evento principal");
            System.out.println("2. Agregar subevento");
            System.out.println("3. Consultar evento");
            System.out.println("4. Actualizar evento");
            System.out.println("5. Eliminar evento");
            System.out.println("6. Mostrar jerarquía");
            System.out.println("7. Recorrido Preorden");
            System.out.println("8. Recorrido Postorden");
            System.out.println("9. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    crearEventoPrincipal();
                    break;
                case 2:
                    agregarSubevento();
                    break;
                case 3:
                    consultarEvento();
                    break;
                case 4:
                    actualizarEvento();
                    break;
                case 5:
                    eliminarEvento();
                    break;
                case 6:
                    arbolEventos.mostrarJerarquia();
                    break;
                case 7:
                    arbolEventos.recorridoPreorden();
                    break;
                case 8:
                    arbolEventos.recorridoPostorden();
                    break;
                case 9:
                    System.out.println("Regresando al menú principal...");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while (opcion != 9);
    }

    private void menuGrafo() {
        int opcion;

        do {
            System.out.println();
            System.out.println(" MENÚ GRAFO DE EVENTOS ");
            System.out.println("1. Crear elemento");
            System.out.println("2. Agregar relación");
            System.out.println("3. Consultar elemento");
            System.out.println("4. Actualizar elemento");
            System.out.println("5. Eliminar elemento");
            System.out.println("6. Eliminar relación");
            System.out.println("7. Mostrar relaciones");
            System.out.println("8. Recorrido BFS");
            System.out.println("9. Recorrido DFS");
            System.out.println("10. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    crearElementoGrafo();
                    break;
                case 2:
                    agregarRelacionGrafo();
                    break;
                case 3:
                    consultarElementoGrafo();
                    break;
                case 4:
                    actualizarElementoGrafo();
                    break;
                case 5:
                    eliminarElementoGrafo();
                    break;
                case 6:
                    eliminarRelacionGrafo();
                    break;
                case 7:
                    grafoEventos.mostrarRelaciones();
                    break;
                case 8:
                    recorridoBFS();
                    break;
                case 9:
                    recorridoDFS();
                    break;
                case 10:
                    System.out.println("Regresando al menú principal...");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while (opcion != 10);
    }

    private void crearEventoPrincipal() {
        System.out.print("Ingrese ID del evento principal: ");
        String id = leerTexto();

        System.out.print("Ingrese nombre del evento: ");
        String nombre = leerTexto();

        System.out.print("Ingrese descripción del evento: ");
        String descripcion = leerTexto();

        arbolEventos.crearEventoPrincipal(id, nombre, descripcion);
    }

    private void agregarSubevento() {
        System.out.print("Ingrese ID del evento padre: ");
        String idPadre = leerTexto();

        System.out.print("Ingrese ID del subevento: ");
        String id = leerTexto();

        System.out.print("Ingrese nombre del subevento: ");
        String nombre = leerTexto();

        System.out.print("Ingrese descripción del subevento: ");
        String descripcion = leerTexto();

        arbolEventos.agregarSubevento(idPadre, id, nombre, descripcion);
    }

    private void consultarEvento() {
        System.out.print("Ingrese ID del evento a consultar: ");
        String id = leerTexto();

        arbolEventos.consultarEvento(id);
    }

    private void actualizarEvento() {
        System.out.print("Ingrese ID del evento a actualizar: ");
        String id = leerTexto();

        System.out.print("Ingrese nuevo nombre: ");
        String nombre = leerTexto();

        System.out.print("Ingrese nueva descripción: ");
        String descripcion = leerTexto();

        arbolEventos.actualizarEvento(id, nombre, descripcion);
    }

    private void eliminarEvento() {
        System.out.print("Ingrese ID del evento a eliminar: ");
        String id = leerTexto();

        arbolEventos.eliminarEvento(id);
    }

    private void crearElementoGrafo() {
        System.out.print("Ingrese ID del elemento: ");
        String id = leerTexto();

        System.out.print("Ingrese nombre del elemento: ");
        String nombre = leerTexto();

        System.out.print("Ingrese tipo del elemento, ejemplo: Participante o Evento: ");
        String tipo = leerTexto();

        grafoEventos.crearElemento(id, nombre, tipo);
    }

    private void agregarRelacionGrafo() {
        System.out.print("Ingrese ID origen: ");
        String idOrigen = leerTexto();

        System.out.print("Ingrese ID destino: ");
        String idDestino = leerTexto();

        grafoEventos.agregarRelacion(idOrigen, idDestino);
    }

    private void consultarElementoGrafo() {
        System.out.print("Ingrese ID del elemento a consultar: ");
        String id = leerTexto();

        grafoEventos.consultarElemento(id);
    }

    private void actualizarElementoGrafo() {
        System.out.print("Ingrese ID del elemento a actualizar: ");
        String id = leerTexto();

        System.out.print("Ingrese nuevo nombre: ");
        String nombre = leerTexto();

        System.out.print("Ingrese nuevo tipo: ");
        String tipo = leerTexto();

        grafoEventos.actualizarElemento(id, nombre, tipo);
    }

    private void eliminarElementoGrafo() {
        System.out.print("Ingrese ID del elemento a eliminar: ");
        String id = leerTexto();

        grafoEventos.eliminarElemento(id);
    }

    private void eliminarRelacionGrafo() {
        System.out.print("Ingrese ID origen: ");
        String idOrigen = leerTexto();

        System.out.print("Ingrese ID destino: ");
        String idDestino = leerTexto();

        grafoEventos.eliminarRelacion(idOrigen, idDestino);
    }

    private void recorridoBFS() {
        System.out.print("Ingrese ID inicial para BFS: ");
        String id = leerTexto();

        grafoEventos.recorridoBFS(id);
    }

    private void recorridoDFS() {
        System.out.print("Ingrese ID inicial para DFS: ");
        String id = leerTexto();

        grafoEventos.recorridoDFS(id);
    }

    private void cargarDatosDePrueba() {
        System.out.println("Cargando datos de prueba...");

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

        System.out.println("Datos de prueba cargados correctamente.");
    }

    private int leerEntero() {
        try {
            int numero = Integer.parseInt(scanner.nextLine());
            return numero;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private String leerTexto() {
        return scanner.nextLine();
    }
}