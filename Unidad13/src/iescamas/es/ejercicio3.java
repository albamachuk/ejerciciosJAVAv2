package iescamas.es;

import java.util.List;

public class ejercicio3 {
	public static void main(String[]args) {
		List<Integer> numeros = List.of(1,2,3,4,5);
		List<Integer> cuadrado = numeros.stream().map(n -> n*n).toList();
		System.out.println(cuadrado);
		
	}
	
}
