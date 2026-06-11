package a;

import java.util.Scanner;

public class Activida9 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Intruduce una frase");
		String frase = sc.nextLine();
		String mensaje = "";
	
		if (frase.startsWith("Javalín, javalón ")&&frase.endsWith(" javalén, len, len")) {
			System.out.println("Es idioma Javalandia");
			frase = frase.replace("Javalín, javalón ", "");
			frase = frase.replace(" javalén, len, len", "");
			System.out.println(frase);
		}else	if (frase.startsWith("Javalín, javalón ")) {
			System.out.println("Es idioma Javalandia");
			frase = frase.replace("Javalín, javalón ", "");
			System.out.println(frase);
			
		} else if (frase.endsWith(" javalén, len, len")){
			System.out.println("Es idioma Javalandia");
			frase = frase.replace(" javalén, len, len", "");
			System.out.println(frase);
		}else {
			System.out.println("No es Javalandia");
		}
		
	}

}
