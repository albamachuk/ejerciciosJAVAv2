package a;

import java.util.Scanner;

public class Actividad13 {
	   public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("Introduce una frase:");
	        String frase = sc.nextLine();

	        int[] contador = new int[27];  

	   
	        for (int i = 0; i < frase.length(); i++) {
	            contarLetra(frase.charAt(i), contador);
	        }
	   }
	   
		 public static void contarLetra(char c, int[] contador) {
		        if (Character.isLetter(c)) {
		            c = Character.toLowerCase(c);   
		            int indice = c - 'a';            
		            contador[indice]++;              
		        }
		 

for (int i = 0; i < contador.length; i++) {
    if (contador[i] > 0) {
        char letra = (char) ('a' + i);
        int veces = contador[i];
        System.out.println(letra + " : " + veces + (veces == 1 ? " vez" : " veces"));
    }
}
		 }
	   }
	   
		     

		    
		    
		