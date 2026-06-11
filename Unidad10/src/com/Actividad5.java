package com;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Actividad5 {

    public static void main(String[] args) {
        final String FICHERO = "numeros.txt"; // constante
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        try (BufferedReader br = new BufferedReader(new FileReader(FICHERO))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                System.out.println(linea);

                try {
                    int num_aux = Integer.parseInt(linea.trim()); // pasar a número

                    if (num_aux < min) {
                        min = num_aux;
                    }

                    if (num_aux > max) {
                        max = num_aux;
                    }

                } catch (NumberFormatException ex) {
                    System.err.println("línea no valida: " + linea);
                }
            }

            System.out.println("El menor número es: " + min);
            System.out.println("El mayor número es: " + max);

        } catch (IOException e) {
            System.err.println("Error leer fichero: " + e.getMessage());
        }
    }
}