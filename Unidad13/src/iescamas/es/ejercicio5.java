package iescamas.es;

import java.util.ArrayList;
import java.util.List;

public class ejercicio5 {
	public static void main(String[]args) {
		List<Integer> numeros = new ArrayList<>(List.of(1,2,3,4,5,6));
		
		List<Integer> numMayor = numeros.stream();
		.filter(n -> n>10).toList();
		System.out.println(numMayor);
	}
}
