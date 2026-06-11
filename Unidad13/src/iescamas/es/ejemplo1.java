package iescamas.es;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ejemplo1 {
	public static void main(String[]args) {
	//	Scanner sc = new Scanner(System.in);
		
		List<Integer> numeros = new ArrayList<>(List.of(1,2,3));
		List<Integer> pares = numeros.stream() 
			. filter(n -> n%2 == 0).toList();
		System.out.println(pares);
				
		List<Integer> impares = numeros.stream() . filter(n -> n%2 != 0).toList();
		System.out.println(impares);
		
		// Mapeo
		List<String> nombres = List.of("Ana","Juan","Alba");
		List<String> mayusculas = nombres.stream(). filter(c -> c.startsWith("Al")).map(n -> n.toUpperCase()).toList();
		
		System.out.println(mayusculas);
		
		
		List<String> capitalizadas = nombres.stream()
				.map(n -> n.substring(0,1) .toUpperCase() + n.substring(1));
				.toList();
		System.out.println(capitalizadas);
		
		int suma = nums.stream().reduce(0, Integer::sum);
		
	}
	
	
	
}
