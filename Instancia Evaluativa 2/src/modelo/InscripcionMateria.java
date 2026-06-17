/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Gonza
 */
public class InscripcionMateria implements Evaluable, Consultable {
    private Estudiante estudiante;
    private Materia materia;
    private double nota1;
    private double nota2;

    // Constructor
    public InscripcionMateria(Estudiante estudiante, Materia materia, double nota1, double nota2) {
        this.estudiante = estudiante;
        this.materia = materia;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    // --- Métodos de las interfaces que creaste ---
    
    @Override
    public double getPromedio() {
        return (nota1 + nota2) / 2.0;
    }

    @Override
    public String getCondicion() {
        double promedio = getPromedio();
        
        // Condiciones: Promocionado (>= 8), Regular (>= 6), Libre (< 6)
        if (promedio >= 8.0) {
            return "Promocionado";
        } else if (promedio >= 6.0) {
            return "Regular";
        } else {
            return "Libre";
        }
    }

    // --- Getters y Setters ---

    public Estudiante getEstudiante() { return estudiante; }
    public void setEstudiante(Estudiante estudiante) { this.estudiante = estudiante; }

    public Materia getMateria() { return materia; }
    public void setMateria(Materia materia) { this.materia = materia; }

    public double getNota1() { return nota1; }
    public void setNota1(double nota1) { this.nota1 = nota1; }

    public double getNota2() { return nota2; }
    public void setNota2(double nota2) { this.nota2 = nota2; }
}
