package ies.camas.es;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class actividad8 {
	

	public static void main(String[] args) {
	Set<Productos> productos = new HashSet<Productos>();
	Productos p1 = new Productos("Pendientes", 100.0);
	Productos p2 = new Productos("Bolso", 156.0);
	Productos p3 = new Productos("Anillo", 50.0);
	
	Map<Productos, Integer> carro = new HashMap <Productos, Integer>();
	carro.put(p1, 3);
	carro.put(p2, 1);
	carro.put(p3, 1);
	Double total = 0.0;
	
	for(Map.Entry<Productos, Integer> elemento : carro.entrySet()) {
		Productos p = elemento.getKey();
	Integer cantidad = elemento.getValue();	
	
	Double subtotal = p.getPrecio() * cantidad;
	System.out.println(p.getNombre()+ " X " + cantidad + " = " + subtotal);
	 total+= subtotal;
	}
	
	System.out.println("Total a pagar = " +  total);
	}
}
