/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Turles
 */
public class Prueba {
    public static void main(String[] args) {
        // 1. Creamos datos falsos
        Estudiante est = new Estudiante(123, "Gonza");
        Materia mat = new Materia(10, "Programacion");
        InscripcionMateria insc = new InscripcionMateria(est, mat, 8.0, 9.0);

        // 2. Imprimimos por consola para ver si calcula bien
        System.out.println("--- PRUEBA DE MI PARTE ---");
        System.out.println("Promedio calculado: " + insc.getPromedio());
        System.out.println("Condicion final: " + insc.getCondicion());
        System.out.println("--------------------------");
    }
}
