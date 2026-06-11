package a;

import java.util.Scanner;

public class Actividad7 {
	
		public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Introduce una frase: ");
	        String frase = sc.nextLine();

	        System.out.print("Introduce la palabra a buscar: ");
	        String palabra = sc.nextLine();

	        int contador = 0;
	        int posicion = 0;

	
	        while ((posicion = frase.indexOf(palabra, posicion)) != -1) {
	            contador++;
	            posicion = posicion + palabra.length(); 
	        }

	        System.out.println("La palabra " + palabra + " aparece " + contador + " veces en la frase");
	    }
	}