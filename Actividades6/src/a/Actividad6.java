package a;

import java.util.Scanner;

public class Actividad6 {
	
	static  Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
	    String original = "Hola mundo";
	    String invertida = invertirCadena(original);
	    System.out.println(invertida);  
	}
	public static String invertirCadena(String cadena) {
		  String invertida = "";
		    for (int i = cadena.length() - 1; i >= 0; i--) {
		        invertida += cadena.charAt(i);
		    }
		    return invertida;
		}
}