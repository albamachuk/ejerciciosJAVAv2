package ies.camas.es;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class ejercicio6 {
	public static void main(String[]args) {
		List<Integer> numeros = new ArrayList<Integer>(List.of(1,3,10,15,12));
		Iterator<Integer> it = numeros.iterator();
		
		while(it.hasNext()) {
			Integer num = it.next();
			if(num % 2 == 0) {
				it.remove();
			}
		}
		
		System.out.println("Los num impares son: " + numeros);
		
			
		}
}
