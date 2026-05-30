package modelo;

import java.io.Serializable;

// clase que guarda los datos de cada alumno
public class Alumno implements Serializable {

    private long carnet;
    private String nombre;
    private String codigoCurso;
    private String seccion;
    private double nota;

    public Alumno(long carnet, String nombre, String codigoCurso, String seccion, double nota) {
        this.carnet = carnet;
        this.nombre = nombre;
        this.codigoCurso = codigoCurso;
        this.seccion = seccion;
        this.nota = nota;
    }

    public long getCarnet() { return carnet; }
    public String getNombre() { return nombre; }
    public String getCodigoCurso() { return codigoCurso; }
    public String getSeccion() { return seccion; }
    public double getNota() { return nota; }

    // esto lo uso para identificar a que lista va cada alumno
    public String getGrupo() {
        return codigoCurso + "-" + seccion;
    }

    @Override
    public String toString() {
        return carnet + " | " + nombre + " | " + codigoCurso + " | " + seccion + " | " + nota;
    }
}
