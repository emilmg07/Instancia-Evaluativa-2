/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Gonza
 */
public class Estudiante {
    private int legajo;
    private String nombreCompleto;

    // Constructor
    public Estudiante(int legajo, String nombreCompleto) {
        this.legajo = legajo;
        this.nombreCompleto = nombreCompleto;
    }

    // Getters y Setters
    public int getLegajo() { return legajo; }
    public void setLegajo(int legajo) { this.legajo = legajo; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
}
