package a;

import java.util.Scanner;

public class Actividad3 {
	public static void main(String[]args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Intruduce una frase palabra por palabra y cuando quieras que termine pon fin");
     String palabra = sc.nextLine();
     String frase = "";
     while(!(palabra.compareToIgnoreCase("fin")== 0)) {
    	 System.out.println(">");
    	 palabra = sc.nextLine();
 if (!(palabra.compareToIgnoreCase("FINHOLA")== 0)) {   	 
     }
    	 frase += palabra + " ";
    	
     
     }
   System.out.println(frase);
}
}


