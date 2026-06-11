package iescamas.es;

import java.util.List;

public class ejercicio4 {
	public static void main(String[]args) {
		List<Integer> numeros = List.of(1,2,3,4,5);
		int suma = numeros.stream().reduce(0, Integer::sum);
		System.out.println(suma);
	}
		
}
