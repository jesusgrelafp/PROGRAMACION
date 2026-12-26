package tema7.practica03;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Práctica 03.4: genera aprobados.csv a partir de alumnos.csv (nombre;edad;nota). */
public class Aprobados {

    record Alumno(String nombre, int edad, double nota) { }

    /** Devuelve el número de líneas ignoradas por tener un formato incorrecto. */
    public static int generar(String entrada, String salida) throws IOException {
        List<Alumno> aprobados = new ArrayList<>();
        int incorrectas = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(entrada))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                try {
                    Alumno a = convertir(linea);
                    if (a.nota() >= 5) aprobados.add(a);
                } catch (IllegalArgumentException e) {
                    incorrectas++;
                }
            }
        }

        aprobados.sort(Comparator.comparingDouble(Alumno::nota).reversed());

        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(salida)))) {
            for (Alumno a : aprobados)
                pw.println(a.nombre() + ";" + a.edad() + ";" + a.nota());
        }
        return incorrectas;
    }

    /** NumberFormatException hereda de IllegalArgumentException: basta capturar esta última. */
    private static Alumno convertir(String linea) {
        String[] campos = linea.split(";");
        if (campos.length != 3) throw new IllegalArgumentException("Faltan o sobran campos");
        return new Alumno(campos[0].trim(), Integer.parseInt(campos[1].trim()),
                          Double.parseDouble(campos[2].trim()));
    }

    public static void main(String[] args) {
        try {
            int errores = generar("src/tema7/ejemplos/alumnos.csv", "src/tema7/ejemplos/aprobados.csv");
            System.out.println("Líneas ignoradas: " + errores);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
