package a;

import java.util.Scanner;

public class Actividad5 {

		static  Scanner sc = new Scanner(System.in);
		public static void main(String[] args) {
			System.out.println("Introduce tu nombre y apellidos y les quito las vocales");

			String nombre = sc.nextLine();
		
	nombre = nombre.replaceAll("[AaáÁEéeÉIiíÍOóoÓUúÚu]", "");

		
	System.out.println("El nombre es: " + nombre);

		}

}
