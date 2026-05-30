package utilidades;

import java.util.ArrayList;
import lista.ListaAlumnos;
import lista.Nodo;
import modelo.Alumno;

public class Simulacion {

    // simula la insercion nodo por nodo cuando se carga el archivo
    public static void mostrarCarga(ArrayList<Alumno> todos, java.util.Map<String, ListaAlumnos> listas) {
        System.out.println();
        System.out.println("  >> Iniciando carga de datos...");
        esperar(300);

        for (int i = 0; i < todos.size(); i++) {
            Alumno a = todos.get(i);

           
            String grupo = a.getGrupo();
            if (!listas.containsKey(grupo)) {
                listas.put(grupo, new ListaAlumnos());
            }
            listas.get(grupo).insertar(a);

            limpiar();
            System.out.println();
            System.out.println("  ================================================");
            System.out.println("   Cargando datos... (" + (i + 1) + "/" + todos.size() + ")");
            System.out.println("  ================================================");
            System.out.println();
            System.out.println("  Agregando: " + a.getNombre() + "  [Curso: " + a.getCodigoCurso() + " Sec." + a.getSeccion() + "]");
            System.out.println();

            
            dibujarLista(listas.get(grupo), "Lista " + grupo);

            esperar(350);
        }

        System.out.println();
        System.out.println("  >> Carga terminada. Total: " + todos.size() + " alumnos.");
        esperar(500);
    }

    // simula el ordenamiento por nota (opcion 5)
    public static void mostrarOrdenamientoNota(ArrayList<Alumno> ordenados) {
        System.out.println();
        System.out.println("  >> Ordenando por nota de mayor a menor...");
        esperar(400);

        for (int paso = 1; paso <= ordenados.size(); paso++) {
            limpiar();
            System.out.println();
            System.out.println("  ================================================");
            System.out.println("   Ordenando por Nota - paso " + paso + " de " + ordenados.size());
            System.out.println("  ================================================");
            System.out.println();
            System.out.println("  CABEZA");

            for (int j = 0; j < paso; j++) {
                Alumno a = ordenados.get(j);
                System.out.println("    |");
                System.out.println("    v");
                System.out.printf("  [ %.2f | %-20s | %d ]%n",
                        a.getNota(), cortarNombre(a.getNombre(), 20), a.getCarnet());
            }

            if (paso < ordenados.size()) {
                System.out.println("    |");
                System.out.println("    v");
                System.out.println("  [ ... ]");
            } else {
                System.out.println("    |");
                System.out.println("    v");
                System.out.println("  [ NULL ]");
            }

            esperar(300);
        }

        System.out.println();
        System.out.println("  >> Ordenamiento completado.");
        esperar(400);
    }

    
    private static void dibujarLista(ListaAlumnos lista, String nombre) {
        System.out.println("  " + nombre + ":");
        System.out.println();

        if (lista.estaVacia()) {
            System.out.println("  [ vacia ]");
            return;
        }

        Nodo aux = lista.getInicio();
        int cont = 0;
        StringBuilder linea = new StringBuilder("  INICIO -> ");

        while (aux != null) {
            String n = cortarNombre(aux.alumno.getNombre(), 10);
            linea.append("[").append(n).append("]");
            if (aux.siguiente != null) {
                linea.append(" -> ");
            } else {
                linea.append(" -> NULL");
            }
            cont++;

            // si ya son 4 nodos en la misma fila, bajo de linea
            if (cont % 4 == 0 && aux.siguiente != null) {
                System.out.println(linea.toString());
                linea = new StringBuilder("            ");
            }

            aux = aux.siguiente;
        }
        System.out.println(linea.toString());
        System.out.println();
    }

    private static String cortarNombre(String s, int max) {
        if (s.length() > max) return s.substring(0, max - 1) + ".";
        return s;
    }

    private static void limpiar() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void esperar(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) {}
    }
}
