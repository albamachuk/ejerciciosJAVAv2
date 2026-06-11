package ies.camas.es;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class ejercicio9 {
	public static void main(String[] args) {
		Map<Productos, Integer> stock = new HashMap <Productos, Integer>();
		Productos p1 = new Productos("Pendientes", 100.0);
		Productos p2 = new Productos("Bolso", 156.0);
		Productos p3 = new Productos("Anillo", 50.0);
		
		stock.put(p1, 12);
		stock.put(p2, 2);
		stock.put(p3, 1);
		
		Set<Entry<Productos, Integer>> def = stock.entrySet();
		
		for(Entry<Productos, Integer> producto : stock.entrySet()) {
			System.out.println(producto.getKey().toString() + "Cantidad = " + producto.getValue());
		}
		
		
	}

}
