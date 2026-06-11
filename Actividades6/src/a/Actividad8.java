package a;

import java.util.Scanner;

public class Actividad8 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Introduce una frase y te digo si es o no palindroma: ");
		String frase = sc.nextLine();
		frase = frase.replace(" ", "");
		String invertida = invertirCadena(frase);
		frase = frase.toLowerCase();
		invertida = invertida.toLowerCase();
		System.out.println("-----------------------");
		if (frase.equals(invertida)) {
			System.out.println("Si es palindroma");
		}else {
			System.out.println("No es");
		}
	}

	public static String invertirCadena(String cadena) {
		String invertida = "";
		for (int i = cadena.length() - 1; i >= 0; i--) {

			invertida += cadena.charAt(i);
		}
		return invertida;
	}
	
}
