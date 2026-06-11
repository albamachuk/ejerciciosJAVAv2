package iescamas.es;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ejercicio1 {
	public static void main(String[]args) {

		List<Integer> numeros = Arrays.asList(1,2,3,4,5);
		numeros.stream().forEach(System.out::println);
		
	}
}
