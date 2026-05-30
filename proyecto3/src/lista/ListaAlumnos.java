package lista;

import modelo.Alumno;

// lista enlazada que se ordena por nombre cada vez que agrego un alumno
public class ListaAlumnos {

    private Nodo inicio;
    private int cantidad;

    public ListaAlumnos() {
        inicio = null;
        cantidad = 0;
    }

    public Nodo getInicio() { return inicio; }
    public int getCantidad() { return cantidad; }
    public boolean estaVacia() { return inicio == null; }

    // inserto el nodo en el lugar que le corresponde segun nombre (A-Z)
    public void insertar(Alumno a) {
        Nodo nuevo = new Nodo(a);
        cantidad++;

        if (inicio == null) {
            inicio = nuevo;
            return;
        }

        // si va antes que el primero
        if (a.getNombre().compareToIgnoreCase(inicio.alumno.getNombre()) <= 0) {
            nuevo.siguiente = inicio;
            inicio = nuevo;
            return;
        }

        // busco donde insertar
        Nodo aux = inicio;
        while (aux.siguiente != null) {
            if (a.getNombre().compareToIgnoreCase(aux.siguiente.alumno.getNombre()) <= 0) {
                break;
            }
            aux = aux.siguiente;
        }
        nuevo.siguiente = aux.siguiente;
        aux.siguiente = nuevo;
    }

    // paso la lista a un arreglo para poder ordenarla de otras formas
    public Alumno[] aArreglo() {
        Alumno[] arr = new Alumno[cantidad];
        Nodo aux = inicio;
        int i = 0;
        while (aux != null) {
            arr[i] = aux.alumno;
            i++;
            aux = aux.siguiente;
        }
        return arr;
    }

   
    public Alumno[] ordenarPorCarnet() {
        Alumno[] arr = aArreglo();
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j].getCarnet() > arr[j + 1].getCarnet()) {
                    Alumno temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }

    public double calcularPromedio() {
        if (estaVacia()) return 0;
        double suma = 0;
        Nodo aux = inicio;
        while (aux != null) {
            suma += aux.alumno.getNota();
            aux = aux.siguiente;
        }
        return suma / cantidad;
    }

    public Alumno notaMasAlta() {
        if (estaVacia()) return null;
        Alumno mayor = inicio.alumno;
        Nodo aux = inicio.siguiente;
        while (aux != null) {
            if (aux.alumno.getNota() > mayor.getNota()) {
                mayor = aux.alumno;
            }
            aux = aux.siguiente;
        }
        return mayor;
    }

    public Alumno notaMasBaja() {
        if (estaVacia()) return null;
        Alumno menor = inicio.alumno;
        Nodo aux = inicio.siguiente;
        while (aux != null) {
            if (aux.alumno.getNota() < menor.getNota()) {
                menor = aux.alumno;
            }
            aux = aux.siguiente;
        }
        return menor;
    }
}
