package co.edu.unicartagena.eventos.arbol;

import java.util.ArrayList;
import java.util.List;

public class NodoEvento {

    private String id;
    private String nombre;
    private String descripcion;
    private List<NodoEvento> subeventos;

    public NodoEvento(String id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.subeventos = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public List<NodoEvento> getSubeventos() {
        return subeventos;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void agregarSubevento(NodoEvento subevento) {
        subeventos.add(subevento);
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | Descripción: " + descripcion;
    }
}