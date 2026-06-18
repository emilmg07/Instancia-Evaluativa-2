/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emilm
 */
package DAO;

import instancia.evaluativa.pkg2.Modelo;
import java.io.*;
import java.util.ArrayList;

public class InscripcionDAO {

    private final String ARCHIVO = "inscripciones.txt";

    public void guardar(ArrayList<Modelo> lista) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO))) {

            for (Modelo m : lista) {
                bw.write(m.toTexto());
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public ArrayList<Modelo> cargar() {

        ArrayList<Modelo> lista = new ArrayList<>();

        File archivo = new File(ARCHIVO);

        if (!archivo.exists()) {
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {
                lista.add(Modelo.fromTexto(linea));
            }

        } catch (IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
        }

        return lista;
    }
}
