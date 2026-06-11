package ies.camas.es;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class ejercicio10 {

	public static void main(String[] args) {
		List<Integer> lista = new ArrayList<Integer>();
	
		lista.add(1);
		lista.add(3);
		lista.add(4);
		lista.add(10);
		
		List<Integer> lista2 = new ArrayList<Integer>(List.of(2,3,4,5,6,7));
		
		Set <Integer> numeros = new TreeSet();
		
		numeros.addAll(lista);
		numeros.addAll(lista2);
		
		System.out.println(numeros);
	}
	
}
