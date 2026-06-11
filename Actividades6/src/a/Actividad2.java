package a;

import java.util.Scanner;

public class Actividad2 {
static  Scanner sc = new Scanner(System.in);

	public static void main(String [] args) {

		System.out.println("Primer jugador introduzca la contraseña");
		String contraseña =sc.nextLine();
		
		System.out.println("que version quieres jugar?");
		String version =sc.nextLine();
		switch (version) {
		}
	 
			System.out.println("version 1 :");
	
		}
		
	
	public static void primeraVersion(String contraseña) {
	String resp = "";
	String intentoContraseña = "";
	System.out.println(contraseña.length());
	System.out.println(contraseña.charAt(0));
	System.out.println(contraseña.charAt(contraseña.length()-1));
	do {
		System.out.println("Adivina la contraseña: ");
		resp = sc.nextLine();
	}while(!resp.equals(contraseña));
	}
	public static void segundaVersion(String contraseña) {
		String resp = "";
		while(true) {
		System.out.println("Jugador dos: Adivina contraseña");
		resp = sc.nextLine();
		if(resp.compareTo(contraseña)> 0) {
			System.out.println("Es mayor");
		}else if (resp.compareTo(contraseña)< 0) {
			System.out.println("Es menor");
		}else {			
			break;
		}
		}
		System.out.println("enhorabuena, ");
	}
	}
