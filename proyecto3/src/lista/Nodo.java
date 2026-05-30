package lista;

import modelo.Alumno;

// cada nodo guarda un alumno y pasa al siguiente
public class Nodo {

    public Alumno alumno;
    public Nodo siguiente;

    public Nodo(Alumno alumno) {
        this.alumno = alumno;
        this.siguiente = null;
    }
}
