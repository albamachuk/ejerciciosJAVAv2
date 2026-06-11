package ies.camas.es;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//Crea una lista de números enteros:
//Añade 10 números introducidos por teclado
//Muestra todos los valores
//Calcula suma y media 

public class ejercicio1 {
public static void main(String[]args) {
	List<Integer> lista = new ArrayList<Integer>();
	Scanner sc = new Scanner(System.in);
	Integer num_aux;
	
	
	//Solicito los numeros
	for(int i= 0; i < 0; i++) {
		System.out.println("Dime un numero: ");
		num_aux = sc.nextInt();
		lista.add(num_aux);
	}
	for (int i= 0; i < 0; i++) {
		System.out.println(lista.get(i));
	}
	mostrar_valores(lista);
	
	
			}
private static double media (List<Integer> lista) {
	double media = (double) calcula_suma(lista) / lista.size();
	return media;
}
private static double calcula_suma (List<Integer> lista) {
	double suma = 0.0;
	for (Integer num : lista) {
		suma+=num;
	}
	return (int) suma;
}
private static void mostrar_valores (List<Integer> lista) {
	for(int i= 0; i < lista.size(); i++) {
		System.out.println(lista.get(i));
	}
}


}
