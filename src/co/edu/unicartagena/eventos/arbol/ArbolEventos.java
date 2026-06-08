package co.edu.unicartagena.eventos.arbol;

public class ArbolEventos {

    private NodoEvento raiz;

    public void crearEventoPrincipal(String id, String nombre, String descripcion) {
        if (raiz == null) {
            raiz = new NodoEvento(id, nombre, descripcion);
            System.out.println("Evento principal creado correctamente.");
        } else {
            System.out.println("Ya existe un evento principal.");
        }
    }

    public void agregarSubevento(String idPadre, String id, String nombre, String descripcion) {
        NodoEvento padre = buscarEvento(idPadre);

        if (padre != null) {
            NodoEvento nuevoSubevento = new NodoEvento(id, nombre, descripcion);
            padre.agregarSubevento(nuevoSubevento);
            System.out.println("Subevento agregado correctamente.");
        } else {
            System.out.println("No se encontró el evento padre.");
        }
    }

    public NodoEvento buscarEvento(String id) {
        return buscarEventoRecursivo(raiz, id);
    }

    private NodoEvento buscarEventoRecursivo(NodoEvento actual, String id) {
        if (actual == null) {
            return null;
        }

        if (actual.getId().equalsIgnoreCase(id)) {
            return actual;
        }

        for (NodoEvento subevento : actual.getSubeventos()) {
            NodoEvento encontrado = buscarEventoRecursivo(subevento, id);

            if (encontrado != null) {
                return encontrado;
            }
        }

        return null;
    }

    public void consultarEvento(String id) {
        NodoEvento evento = buscarEvento(id);

        if (evento != null) {
            System.out.println("Evento encontrado:");
            System.out.println(evento);
        } else {
            System.out.println("No se encontró el evento.");
        }
    }

    public void actualizarEvento(String id, String nuevoNombre, String nuevaDescripcion) {
        NodoEvento evento = buscarEvento(id);

        if (evento != null) {
            evento.setNombre(nuevoNombre);
            evento.setDescripcion(nuevaDescripcion);
            System.out.println("Evento actualizado correctamente.");
        } else {
            System.out.println("No se encontró el evento a actualizar.");
        }
    }

    public void eliminarEvento(String id) {
        if (raiz == null) {
            System.out.println("No hay eventos registrados.");
            return;
        }

        if (raiz.getId().equalsIgnoreCase(id)) {
            raiz = null;
            System.out.println("Evento principal eliminado correctamente.");
            return;
        }

        boolean eliminado = eliminarEventoRecursivo(raiz, id);

        if (eliminado) {
            System.out.println("Evento eliminado correctamente.");
        } else {
            System.out.println("No se encontró el evento a eliminar.");
        }
    }

    private boolean eliminarEventoRecursivo(NodoEvento actual, String id) {
        for (int i = 0; i < actual.getSubeventos().size(); i++) {
            NodoEvento subevento = actual.getSubeventos().get(i);

            if (subevento.getId().equalsIgnoreCase(id)) {
                actual.getSubeventos().remove(i);
                return true;
            }

            boolean eliminado = eliminarEventoRecursivo(subevento, id);

            if (eliminado) {
                return true;
            }
        }

        return false;
    }

    public void recorridoPreorden() {
        System.out.println("Recorrido Preorden:");
        recorridoPreordenRecursivo(raiz, 0);
    }

    private void recorridoPreordenRecursivo(NodoEvento actual, int nivel) {
        if (actual == null) {
            return;
        }

        imprimirConNivel(actual, nivel);

        for (NodoEvento subevento : actual.getSubeventos()) {
            recorridoPreordenRecursivo(subevento, nivel + 1);
        }
    }

    public void recorridoPostorden() {
        System.out.println("Recorrido Postorden:");
        recorridoPostordenRecursivo(raiz, 0);
    }

    private void recorridoPostordenRecursivo(NodoEvento actual, int nivel) {
        if (actual == null) {
            return;
        }

        for (NodoEvento subevento : actual.getSubeventos()) {
            recorridoPostordenRecursivo(subevento, nivel + 1);
        }

        imprimirConNivel(actual, nivel);
    }

    public void mostrarJerarquia() {
        System.out.println("Jerarquía de eventos:");
        recorridoPreordenRecursivo(raiz, 0);
    }

    private void imprimirConNivel(NodoEvento evento, int nivel) {
        String espacios = "  ".repeat(nivel);
        System.out.println(espacios + "- " + evento);
    }
}