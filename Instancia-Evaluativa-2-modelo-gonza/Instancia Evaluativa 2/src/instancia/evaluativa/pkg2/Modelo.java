/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package instancia.evaluativa.pkg2;

import java.util.ArrayList;

public class Modelo {

    private String nombre;
    private String codigo;
    private int cuatrimestre;
    private int anio;
    private ArrayList<Double> notas;
    private int asistencias;
    private int clasesTotales;

    public Modelo(String nombre, String codigo, int cuatrimestre, int anio) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.cuatrimestre = cuatrimestre;
        this.anio = anio;
        this.notas = new ArrayList<>();
        this.asistencias = 0;
        this.clasesTotales = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getCuatrimestre() {
        return cuatrimestre;
    }

    public int getAnio() {
        return anio;
    }

    public void agregarNota(double nota) {
        notas.add(nota);
    }

    public void registrarAsistencia(boolean presente) {
        clasesTotales++;

        if (presente) {
            asistencias++;
        }
    }

    public double getPorcentajeAsistencia() {
        if (clasesTotales == 0) {
            return 100;
        }

        return (asistencias * 100.0) / clasesTotales;
    }

    public double getPromedio() {
        if (notas.isEmpty()) {
            return 0;
        }

        double suma = 0;

        for (double nota : notas) {
            suma += nota;
        }

        return suma / notas.size();
    }

    public String getCondicion() {
        if (getPorcentajeAsistencia() < 75) {
            return "Libre";
        }

        if (getPromedio() >= 7) {
            return "Promocionado";
        }

        if (getPromedio() >= 4) {
            return "Regular";
        }

        return "En riesgo";
    }
    public String toTexto() {
    return nombre + ";" +
           codigo + ";" +
           cuatrimestre + ";" +
           anio;
}

public static Modelo fromTexto(String linea) {
    String[] partes = linea.split(";");

    return new Modelo(
        partes[0],
        partes[1],
        Integer.parseInt(partes[2]),
        Integer.parseInt(partes[3])
    );
}
}
