/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package instancia.evaluativa.pkg2;

import java.util.ArrayList;

public class Controlador {

    private ArrayList<Modelo> materias;

    public Controlador() {
        materias = new ArrayList<>();
    }

    public String inscribirMateria(String nombre, String codigo, int cuatrimestre, int anio) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return "El nombre no puede estar vacío.";
        }

        if (codigo == null || codigo.trim().isEmpty()) {
            return "El código no puede estar vacío.";
        }

        if (codigo.length() < 3 || codigo.length() > 10) {
            return "El código debe tener entre 3 y 10 caracteres.";
        }

        if (cuatrimestre != 1 && cuatrimestre != 2) {
            return "El cuatrimestre debe ser 1 o 2.";
        }

        for (Modelo m : materias) {
            if (m.getCodigo().equalsIgnoreCase(codigo)) {
                return "Ya existe una materia con ese código.";
            }
        }

        Modelo nueva = new Modelo(nombre, codigo, cuatrimestre, anio);
        materias.add(nueva);

        return "Materia inscripta correctamente.";
    }

    public String darDeBajaMateria(String codigo) {
        for (Modelo m : materias) {
            if (m.getCodigo().equalsIgnoreCase(codigo)) {
                materias.remove(m);
                return "Materia dada de baja correctamente.";
            }
        }

        return "No se encontró la materia.";
    }

    public String registrarNota(String codigo, double nota) {
        if (nota < 0 || nota > 10) {
            return "La nota debe estar entre 0 y 10.";
        }

        for (Modelo m : materias) {
            if (m.getCodigo().equalsIgnoreCase(codigo)) {
                m.agregarNota(nota);
                return "Nota registrada correctamente.";
            }
        }

        return "No se encontró la materia.";
    }

    public String registrarAsistencia(String codigo, boolean presente) {
        for (Modelo m : materias) {
            if (m.getCodigo().equalsIgnoreCase(codigo)) {
                m.registrarAsistencia(presente);

                if (m.getPorcentajeAsistencia() < 75) {
                    return "Asistencia registrada. Atención: asistencia menor al 75%.";
                }

                return "Asistencia registrada correctamente.";
            }
        }

        return "No se encontró la materia.";
    }

    public ArrayList<Modelo> obtenerMaterias() {
        return materias;
    }

    public ArrayList<Modelo> obtenerMateriasEnRiesgo() {
        ArrayList<Modelo> riesgo = new ArrayList<>();

        for (Modelo m : materias) {
            double asistencia = m.getPorcentajeAsistencia();

            if (asistencia >= 75 && asistencia <= 85) {
                riesgo.add(m);
            }
        }

        return riesgo;
    }
}