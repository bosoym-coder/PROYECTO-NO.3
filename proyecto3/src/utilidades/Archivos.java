package utilidades;

import modelo.Alumno;
import java.io.*;
import java.util.ArrayList;

public class Archivos {

    // verifica si el archivo existe
    public static boolean existe(String ruta) {
        File f = new File(ruta);
        return f.exists();
    }

    // lee el archivo y devuelve todos los alumnos en una lista normal
    public static ArrayList<Alumno> leer(String ruta) throws IOException {
        ArrayList<Alumno> lista = new ArrayList<>();
        BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(ruta), "UTF-8"));
        String linea;

        while ((linea = br.readLine()) != null) {
            linea = linea.trim();
            if (linea.isEmpty()) continue;

            String[] datos = linea.split(",");
            if (datos.length < 5) continue;

            try {
                long carnet        = Long.parseLong(datos[0].trim());
                String nombre      = datos[1].trim();
                String codCurso    = datos[2].trim();
                String seccion     = datos[3].trim();
                double nota        = Double.parseDouble(datos[4].trim());
                lista.add(new Alumno(carnet, nombre, codCurso, seccion, nota));
            } catch (NumberFormatException e) {
                // si una linea tiene error la salto
                System.out.println("  linea con error, se omite: " + linea);
            }
        }
        br.close();
        return lista;
    }

    // muestra el archivo tal como esta guardado
    public static void mostrarOriginal(String ruta) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(ruta), "UTF-8"));
        String linea;
        int num = 1;
        System.out.println();
        while ((linea = br.readLine()) != null) {
            if (!linea.trim().isEmpty()) {
                System.out.println("  " + num + ". " + linea);
                num++;
            }
        }
        br.close();
    }
}
