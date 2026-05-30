import java.io.IOException;
import java.util.*;
import lista.ListaAlumnos;
import lista.Nodo;
import modelo.Alumno;
import utilidades.Archivos;
import utilidades.Simulacion;

public class Main {

    static Scanner teclado = new Scanner(System.in);

   
    static String rutaArchivo = "";
    static boolean archivoListo = false;

    
    static Map<String, ListaAlumnos> listas = new LinkedHashMap<>();

    // todos los alumnos juntos, los uso para la opcion 5
    static ArrayList<Alumno> todosAlumnos = new ArrayList<>();

    static boolean datosCargados = false;

    public static void main(String[] args) {
        System.out.println();
        System.out.println("  =============================================");
        System.out.println("   Universidad Mariano Galvez de Guatemala");
        System.out.println("   Facultad de Ing. en Sistemas");
        System.out.println("   Programacion I  -  Proyecto 3");
        System.out.println("   Lista Enlazada Ordenada - Simulacion");
        System.out.println("  =============================================");

        int op = 0;
        while (op != 8) {
            mostrarMenu();
            try {
                op = Integer.parseInt(teclado.nextLine().trim());
            } catch (NumberFormatException e) {
                op = 0;
            }

            switch (op) {
                case 1: opcion1(); break;
                case 2: opcion2(); break;
                case 3: opcion3(); break;
                case 4: opcion4(); break;
                case 5: opcion5(); break;
                case 6: opcion6(); break;
                case 7: opcion7(); break;
                case 8:
                    System.out.println();
                    System.out.println("  Saliendo del programa...");
                    break;
                default:
                    System.out.println("  Opcion no valida, intente de nuevo.");
            }
        }
    }

    static void mostrarMenu() {
        System.out.println();
        System.out.println("  ------------------------------------------");
        System.out.println("               MENU PRINCIPAL");
        System.out.println("  ------------------------------------------");
        System.out.println("   1. Establecer y ver contenido del archivo");
        System.out.println("   2. Cargar datos a las listas (simulacion)");
        System.out.println("   3. Ver datos ordenados por Nombre");
        System.out.println("   4. Ver datos ordenados por Carnet");
        System.out.println("   5. Ver datos ordenados por Nota (mayor a menor)");
        System.out.println("   6. Ver notas mas alta y mas baja por seccion");
        System.out.println("   7. Ver promedio por seccion");
        System.out.println("   8. Salir");
        System.out.println("  ------------------------------------------");
        System.out.print("  Opcion: ");
    }

    // OPCION 1 - establecer archivo y mostrar contenido
    
    static void opcion1() {
        System.out.println();
        System.out.println("  === OPCION 1: ARCHIVO DE DATOS ===");

        if (!archivoListo) {
            System.out.print("  Ingrese el nombre o ruta del archivo: ");
            rutaArchivo = teclado.nextLine().trim();

            if (!Archivos.existe(rutaArchivo)) {
                System.out.println("  ERROR: No se encontro el archivo '" + rutaArchivo + "'");
                System.out.println("  Verifique la ruta e intente de nuevo.");
                rutaArchivo = "";
                return;
            }
            archivoListo = true;
            System.out.println("  Archivo encontrado correctamente.");
        } else {
            System.out.println("  Archivo actual: " + rutaArchivo);
        }

        System.out.println();
        System.out.println("  Contenido del archivo:");
        System.out.println("  ------------------------------------------");
        try {
            Archivos.mostrarOriginal(rutaArchivo);
        } catch (IOException e) {
            System.out.println("  Error al leer: " + e.getMessage());
        }
        System.out.println("  ------------------------------------------");
        continuar();
    }

    // OPCION 2 - cargar datos con simulacion
    
    static void opcion2() {
        System.out.println();
        System.out.println("  === OPCION 2: CARGAR DATOS ===");

        if (!archivoListo) {
            System.out.println("  Primero debe establecer el archivo en la Opcion 1.");
            return;
        }
        if (datosCargados) {
            System.out.println("  Los datos ya estan cargados (" + todosAlumnos.size() + " alumnos).");
            return;
        }

        try {
            ArrayList<Alumno> leidos = Archivos.leer(rutaArchivo);
            if (leidos.isEmpty()) {
                System.out.println("  El archivo no tiene registros validos.");
                return;
            }

   
            todosAlumnos.addAll(leidos);

           
            Simulacion.mostrarCarga(leidos, listas);

            datosCargados = true;
            System.out.println("  Listas creadas: " + listas.size());
            System.out.println("  Total alumnos: " + todosAlumnos.size());

        } catch (IOException e) {
            System.out.println("  Error al leer el archivo: " + e.getMessage());
        }
        continuar();
    }

    
    // OPCION 3 - ordenado por nombre A-Z (ya viene asi de la lista)
    
    static void opcion3() {
        System.out.println();
        System.out.println("  === OPCION 3: DATOS POR NOMBRE (A-Z) ===");

        if (!datosCargados) { sinDatos(); return; }

        List<String> grupos = new ArrayList<>(listas.keySet());
        Collections.sort(grupos);

        for (String g : grupos) {
            ListaAlumnos lista = listas.get(g);
            String[] partes = g.split("-");
            System.out.println();
            System.out.println("  Curso: " + partes[0] + "   Seccion: " + partes[1]);
            System.out.println("  %-25s  %-12s  %s".formatted("Nombre", "Carnet", "Nota"));
            System.out.println("  " + "-".repeat(50));

            Nodo aux = lista.getInicio();
            while (aux != null) {
                System.out.printf("  %-25s  %-12d  %.2f%n",
                        aux.alumno.getNombre(), aux.alumno.getCarnet(), aux.alumno.getNota());
                aux = aux.siguiente;
            }
        }
        continuar();
    }

    
    // OPCION 4 - ordenado por carnet
    
    static void opcion4() {
        System.out.println();
        System.out.println("  === OPCION 4: DATOS POR CARNET (menor a mayor) ===");

        if (!datosCargados) { sinDatos(); return; }

        List<String> grupos = new ArrayList<>(listas.keySet());
        Collections.sort(grupos);

        for (String g : grupos) {
            ListaAlumnos lista = listas.get(g);
            String[] partes = g.split("-");
            System.out.println();
            System.out.println("  Curso: " + partes[0] + "   Seccion: " + partes[1]);
            System.out.println("  %-12s  %-25s  %s".formatted("Carnet", "Nombre", "Nota"));
            System.out.println("  " + "-".repeat(50));

            Alumno[] ordenados = lista.ordenarPorCarnet();
            for (Alumno a : ordenados) {
                System.out.printf("  %-12d  %-25s  %.2f%n",
                        a.getCarnet(), a.getNombre(), a.getNota());
            }
        }
        continuar();
    }

    // OPCION 5 - todos ordenados por nota de mayor a menor + simulacion
   
    static void opcion5() {
        System.out.println();
        System.out.println("  === OPCION 5: DATOS POR NOTA (mayor a menor) ===");

        if (!datosCargados) { sinDatos(); return; }

        
        ArrayList<Alumno> copia = new ArrayList<>(todosAlumnos);
        for (int i = 0; i < copia.size() - 1; i++) {
            int maxPos = i;
            for (int j = i + 1; j < copia.size(); j++) {
                if (copia.get(j).getNota() > copia.get(maxPos).getNota()) {
                    maxPos = j;
                }
            }
            Alumno tmp = copia.get(i);
            copia.set(i, copia.get(maxPos));
            copia.set(maxPos, tmp);
        }

        
        Simulacion.mostrarOrdenamientoNota(copia);

        
        System.out.println();
        System.out.println("  === LISTA FINAL - NOTAS DE MAYOR A MENOR ===");
        System.out.printf("  %-8s  %-12s  %-25s  %s  %s%n",
                "Nota", "Carnet", "Nombre", "Curso", "Sec.");
        System.out.println("  " + "-".repeat(65));
        for (Alumno a : copia) {
            System.out.printf("  %-8.2f  %-12d  %-25s  %-5s  %s%n",
                    a.getNota(), a.getCarnet(), a.getNombre(),
                    a.getCodigoCurso(), a.getSeccion());
        }
        continuar();
    }

    // OPCION 6 - 5 notas mas altas y 5 mas bajas por seccion

    static void opcion6() {
        System.out.println();
        System.out.println("  === OPCION 6: NOTAS MAS ALTAS Y MAS BAJAS ===");

        if (!datosCargados) { sinDatos(); return; }

        List<String> grupos = new ArrayList<>(listas.keySet());
        Collections.sort(grupos);

        for (String g : grupos) {
            ListaAlumnos lista = listas.get(g);
            String[] partes = g.split("-");
            System.out.println();
            System.out.println("  Curso: " + partes[0] + "   Seccion: " + partes[1]);

            
            Alumno[] arr = lista.aArreglo();
            Arrays.sort(arr, (x, y) -> Double.compare(y.getNota(), x.getNota()));

            int top = Math.min(5, arr.length);

            System.out.println();
            System.out.println("  --- 5 NOTAS MAS ALTAS ---");
            System.out.printf("  %-8s  %-25s  %-12s  %s  %s%n",
                    "Nota", "Alumno", "Carnet", "Curso", "Sec.");
            System.out.println("  " + "-".repeat(65));
            for (int i = 0; i < top; i++) {
                System.out.printf("  %-8.2f  %-25s  %-12d  %-5s  %s%n",
                        arr[i].getNota(), arr[i].getNombre(), arr[i].getCarnet(),
                        arr[i].getCodigoCurso(), arr[i].getSeccion());
            }

            System.out.println();
            System.out.println("  --- 5 NOTAS MAS BAJAS ---");
            System.out.printf("  %-8s  %-25s  %-12s  %s  %s%n",
                    "Nota", "Alumno", "Carnet", "Curso", "Sec.");
            System.out.println("  " + "-".repeat(65));
            for (int i = arr.length - 1; i >= arr.length - top; i--) {
                System.out.printf("  %-8.2f  %-25s  %-12d  %-5s  %s%n",
                        arr[i].getNota(), arr[i].getNombre(), arr[i].getCarnet(),
                        arr[i].getCodigoCurso(), arr[i].getSeccion());
            }
        }
        continuar();
    }

  
    // OPCION 7 - promedio por seccion
    
    static void opcion7() {
        System.out.println();
        System.out.println("  === OPCION 7: PROMEDIO POR SECCION ===");

        if (!datosCargados) { sinDatos(); return; }

        System.out.printf("%n  %-10s  %-8s  %-8s  %s%n", "Curso", "Seccion", "Alumnos", "Promedio");
        System.out.println("  " + "-".repeat(45));

        List<String> grupos = new ArrayList<>(listas.keySet());
        Collections.sort(grupos);

        for (String g : grupos) {
            ListaAlumnos lista = listas.get(g);
            String[] partes = g.split("-");
            double prom = lista.calcularPromedio();
            System.out.printf("  %-10s  %-8s  %-8d  %.2f%n",
                    partes[0], partes[1], lista.getCantidad(), prom);
        }
        continuar();
    }

    
    // metodos de apoyo
    
    static void sinDatos() {
        System.out.println("  Aun no hay datos cargados.");
        System.out.println("  Ejecute primero la opcion 1 y luego la opcion 2.");
    }

    static void continuar() {
        System.out.println();
        System.out.print("  Presione ENTER para regresar al menu...");
        teclado.nextLine();
    }
}
