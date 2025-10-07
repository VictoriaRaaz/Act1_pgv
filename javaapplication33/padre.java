package javaapplication33;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class padre {

    public static void main(String[] args) {
        String rutaCarpeta = "C:/Users/victo/Documents/NetBeansProjects/JavaApplication33/src/javaapplication33/datos/";

        File carpeta = new File(rutaCarpeta);
        if (!carpeta.exists() || !carpeta.isDirectory()) {
            System.out.println("La ruta especificada no existe o no es una carpeta: " + rutaCarpeta);
            return;
        }

        // Filtrara los ficheros datos.txt
        File[] ficheros = carpeta.listFiles((dir, name) -> name.startsWith("datos") && name.endsWith(".txt"));

        if (ficheros == null || ficheros.length == 0) {
            System.out.println("No se encontraron ficheros de datosX.txt en " + rutaCarpeta);
            return;
        }

        List<Process> procesos = new ArrayList<>();

        try {
            // Crear un proceso hijo por cada fichero de entrada
            for (File f : ficheros) {
                String rutaEntrada = f.getAbsolutePath();
                String nombreBase = f.getName().replace(".txt", "");
                String rutaSalida = new File(carpeta, nombreBase + ".res").getAbsolutePath();

                // Ejecutar la clase hijo
                ProcessBuilder pb = new ProcessBuilder(
                        "java",
                        "javaapplication33.hijo",
                        rutaEntrada,
                        rutaSalida
                );

                pb.directory(new File(".")); // ejecutar desde el proyecto actual
                pb.redirectErrorStream(true);

                Process p = pb.start();
                procesos.add(p);


                // Capturar salida del hijo
                try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                    String linea;
                    while ((linea = br.readLine()) != null) {
                        System.out.println("[Hijo " + f.getName() + "] " + linea);
                    }
                }
            }

            // Esperar a que todos los hijos terminen
            for (Process p : procesos) {
                p.waitFor();
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
