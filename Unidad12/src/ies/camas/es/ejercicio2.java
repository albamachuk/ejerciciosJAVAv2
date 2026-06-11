package ies.camas.es;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class ejercicio2 {
	public static void main(String[]args) {
	Scanner sc = new Scanner(System.in);
	
	List<Integer> lista = new ArrayList<Integer>(List.of(1,2,3));
	Set<Integer> lista2 = new HashSet<Integer> (lista);
	ArrayList<Integer> lista_total = new ArrayList<Integer>(lista2);
	System.out.println("Resultado final: " + lista_total);
}
}
