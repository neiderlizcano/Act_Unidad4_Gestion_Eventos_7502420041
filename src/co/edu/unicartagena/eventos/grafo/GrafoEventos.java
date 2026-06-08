package co.edu.unicartagena.eventos.grafo;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Set;

public class GrafoEventos {

    private Map<String, NodoGrafo> nodos;
    private Map<String, Set<String>> relaciones;

    public GrafoEventos() {
        nodos = new LinkedHashMap<>();
        relaciones = new LinkedHashMap<>();
    }

    public void crearElemento(String id, String nombre, String tipo) {
        if (nodos.containsKey(id)) {
            System.out.println("Ya existe un elemento con ese ID.");
            return;
        }

        NodoGrafo nuevoNodo = new NodoGrafo(id, nombre, tipo);
        nodos.put(id, nuevoNodo);
        relaciones.put(id, new LinkedHashSet<>());

        System.out.println("Elemento creado correctamente.");
    }

    public void consultarElemento(String id) {
        NodoGrafo nodo = nodos.get(id);

        if (nodo != null) {
            System.out.println("Elemento encontrado:");
            System.out.println(nodo);
        } else {
            System.out.println("No se encontró el elemento.");
        }
    }

    public void actualizarElemento(String id, String nuevoNombre, String nuevoTipo) {
        NodoGrafo nodo = nodos.get(id);

        if (nodo != null) {
            nodo.setNombre(nuevoNombre);
            nodo.setTipo(nuevoTipo);
            System.out.println("Elemento actualizado correctamente.");
        } else {
            System.out.println("No se encontró el elemento a actualizar.");
        }
    }

    public void eliminarElemento(String id) {
        if (!nodos.containsKey(id)) {
            System.out.println("No se encontró el elemento a eliminar.");
            return;
        }

        nodos.remove(id);
        relaciones.remove(id);

        for (Set<String> conexiones : relaciones.values()) {
            conexiones.remove(id);
        }

        System.out.println("Elemento eliminado correctamente.");
    }

    public void agregarRelacion(String idOrigen, String idDestino) {
        if (!nodos.containsKey(idOrigen) || !nodos.containsKey(idDestino)) {
            System.out.println("No se puede crear la relación porque uno de los elementos no existe.");
            return;
        }

        relaciones.get(idOrigen).add(idDestino);
        relaciones.get(idDestino).add(idOrigen);

        System.out.println("Relación agregada correctamente.");
    }

    public void eliminarRelacion(String idOrigen, String idDestino) {
        if (!nodos.containsKey(idOrigen) || !nodos.containsKey(idDestino)) {
            System.out.println("No se puede eliminar la relación porque uno de los elementos no existe.");
            return;
        }

        relaciones.get(idOrigen).remove(idDestino);
        relaciones.get(idDestino).remove(idOrigen);

        System.out.println("Relación eliminada correctamente.");
    }

    public void mostrarRelaciones() {
        System.out.println("Relaciones del grafo:");

        for (String id : relaciones.keySet()) {
            System.out.println(nodos.get(id));

            for (String conectado : relaciones.get(id)) {
                System.out.println("  -> " + nodos.get(conectado));
            }
        }
    }

    public void recorridoBFS(String idInicio) {
        if (!nodos.containsKey(idInicio)) {
            System.out.println("No existe el nodo inicial para el recorrido BFS.");
            return;
        }

        System.out.println("Recorrido BFS desde " + idInicio + ":");

        Set<String> visitados = new HashSet<>();
        Queue<String> cola = new LinkedList<>();

        visitados.add(idInicio);
        cola.add(idInicio);

        while (!cola.isEmpty()) {
            String actual = cola.poll();
            System.out.println("- " + nodos.get(actual));

            for (String vecino : relaciones.get(actual)) {
                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    cola.add(vecino);
                }
            }
        }
    }

    public void recorridoDFS(String idInicio) {
        if (!nodos.containsKey(idInicio)) {
            System.out.println("No existe el nodo inicial para el recorrido DFS.");
            return;
        }

        System.out.println("Recorrido DFS desde " + idInicio + ":");

        Set<String> visitados = new HashSet<>();
        recorridoDFSRecursivo(idInicio, visitados);
    }

    private void recorridoDFSRecursivo(String idActual, Set<String> visitados) {
        visitados.add(idActual);
        System.out.println("- " + nodos.get(idActual));

        for (String vecino : relaciones.get(idActual)) {
            if (!visitados.contains(vecino)) {
                recorridoDFSRecursivo(vecino, visitados);
            }
        }
    }
}