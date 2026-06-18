/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

public class Materia {
  private int idMateria;
    private String nombre;
    private String codigo;
    private int cuatrimestre; // 1 o 2
    private int anio;

     // Constructor original (se mantiene para no romper código existente)
    public Materia(int idMateria, String nombre) {
        this.idMateria = idMateria;
        this.nombre = nombre;
        this.codigo = "";
        this.cuatrimestre = 0;
        this.anio = 0;
    }
//----------------------------------------------------------------------------------------------------------------gonza
    // Getters y Setters
    public int getIdMateria() { return idMateria; }
    public void setIdMateria(int idMateria) { this.idMateria = idMateria; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
     
    public Materia(int idMateria, String nombre, String codigo, int cuatrimestre, int anio) {
        this.idMateria = idMateria;
        this.nombre = nombre;
        this.codigo = codigo;
        this.cuatrimestre = cuatrimestre;
        this.anio = anio;
    }
//----------------------------------------------------------------------------------------------------------------tomi
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public int getCuatrimestre() { return cuatrimestre; }
    public void setCuatrimestre(int cuatrimestre) { this.cuatrimestre = cuatrimestre; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    // ── Persistencia (por si el DAO la necesita) ────────────
    public String toTexto() {
        return idMateria + ";" + nombre + ";" + codigo + ";" + cuatrimestre + ";" + anio;
    }

    public static Materia fromTexto(String linea) {
        String[] partes = linea.split(";");
        int idMateria = Integer.parseInt(partes[0]);
        String nombre = partes[1];
        String codigo = partes[2];
        int cuatrimestre = Integer.parseInt(partes[3]);
        int anio = Integer.parseInt(partes[4]);
        return new Materia(idMateria, nombre, codigo, cuatrimestre, anio);
    }
    // ╔══════════════════════════════════════════════════════╗
    // ║  VALIDACIONES                                         ║
    // ║  El Controlador llama a este método antes de crear    ║
    // ║  una Materia nueva. Devuelve null si todo está bien,  ║
    // ║  o un mensaje de error para mostrar en un JOptionPane.║
    // ╚══════════════════════════════════════════════════════╝
    public static String validar(String nombre, String codigo, int cuatrimestre, ArrayList<Materia> existentes) {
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
        if (existentes != null) {
            for (Materia m : existentes) {
                if (m.getCodigo() != null && m.getCodigo().equalsIgnoreCase(codigo)) {
                    return "Ya existe una materia con ese código.";
                }
            }
        }
        return null; // null = los datos son válidos
    }
    // ╔══════════════════════════════════════════════════════╗
    // ║  BÚSQUEDA                                             ║
    // ║  El Controlador las usa para el campo de búsqueda de  ║
    // ║  la Vista (por código exacto o por nombre parcial).   ║
    // ╚══════════════════════════════════════════════════════╝
    public static Materia buscarPorCodigo(ArrayList<Materia> lista, String codigo) {
        if (lista == null || codigo == null) return null;
        for (Materia m : lista) {
            if (m.getCodigo() != null && m.getCodigo().equalsIgnoreCase(codigo)) {
                return m;
            }
        }
        return null; // no se encontró
    }
    public static ArrayList<Materia> buscarPorNombre(ArrayList<Materia> lista, String texto) {
        ArrayList<Materia> resultado = new ArrayList<>();
        if (lista == null || texto == null) return resultado;

        String textoBuscado = texto.toLowerCase().trim();
        for (Materia m : lista) {
            if (m.getNombre() != null && m.getNombre().toLowerCase().contains(textoBuscado)) {
                resultado.add(m);
            }
        }
        return resultado;

    }
    // ╔══════════════════════════════════════════════════════╗
    // ║  LISTADOS                                             ║
    // ║  El Controlador las usa para llenar la JTable / JList║
    // ║  ya ordenadas o filtradas, sin tocar la lista original║
    // ╚══════════════════════════════════════════════════════╝
    public static ArrayList<Materia> ordenarPorNombre(ArrayList<Materia> lista) {
        ArrayList<Materia> copia = new ArrayList<>(lista);
        copia.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));
        return copia;
    }

    public static ArrayList<Materia> ordenarPorCodigo(ArrayList<Materia> lista) {
        ArrayList<Materia> copia = new ArrayList<>(lista);
        copia.sort((a, b) -> a.getCodigo().compareToIgnoreCase(b.getCodigo()));
        return copia;
    }

    public static ArrayList<Materia> filtrarPorCuatrimestre(ArrayList<Materia> lista, int cuatrimestre) {
        ArrayList<Materia> resultado = new ArrayList<>();
        for (Materia m : lista) {
            if (m.getCuatrimestre() == cuatrimestre) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    @Override
    public String toString() {
        return nombre + " (" + codigo + ")";
    }

}
