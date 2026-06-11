package a;

import java.util.Scanner;

public class Actividad4 {
	static  Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		String frase = sc.nextLine();
		System.out.println("Introduce una frase y te indico cuantes espacios tiene");
int contadorEspacios = 0;

for(int i= 0;i< frase.length(); i++) {
	char letra = frase.charAt(i);
	if (letra == ' ') {
		contadorEspacios++;
	}
}
System.out.println("Hay "+contadorEspacios+ " espacios");
	}

}
