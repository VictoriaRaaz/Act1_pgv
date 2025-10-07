package javaapplication33;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class hijo {

    public static void main(String[] args) {

        String entrada = args[0];
        String salida = args[1];

        int totalVocales = 0;
        int totalPalabras = 0;

        try (
                BufferedReader br = new BufferedReader(new FileReader(entrada)); BufferedWriter bw = new BufferedWriter(new FileWriter(new File(salida).getParent() + File.separator + "minusculas-" + new File(salida).getName()))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                linea = linea.trim();   //quita los espacios al principio y al final de cada línea
                if (linea.isEmpty()) {  //ignora las líenas vacías
                    continue;           //y continúa con las siguientes líneas
                }

                String minuscula = linea.toLowerCase();  //pasa a minúsculas cada línea
                bw.write(minuscula);
                bw.newLine(); //y escribe la línea convertida a minúscula en otro archivo

                totalVocales += contarVocales(minuscula);
                totalPalabras++;  //cuenta las vocales que haya
            }

            bw.flush();

            // Escribir resultados en ficheros separados
            String carpetaSalida = new File(salida).getParent();
            String nombreBase = new File(salida).getName();

            try (BufferedWriter bwVoc = new BufferedWriter(
                    new FileWriter(carpetaSalida + File.separator + "vocales-" + nombreBase))) {
                bwVoc.write(String.valueOf(totalVocales));
            }

            try (BufferedWriter bwPal = new BufferedWriter(
                    new FileWriter(carpetaSalida + File.separator + "palabras-" + nombreBase))) {
                bwPal.write(String.valueOf(totalPalabras));
            }

            System.out.println("Procesado " + entrada + ": " + totalPalabras + " palabras, " + totalVocales + " vocales.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //Método que cuenta las vocales que hay dentro de cada archivo datosX.txt
    private static int contarVocales(String texto) {
        int contador = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if ("aeiouáéíóúü".indexOf(c) >= 0) {
                contador++;
            }
        }
        return contador;
    }
}
