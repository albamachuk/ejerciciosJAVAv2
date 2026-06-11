package ies.camas.es;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class ejercicio11 {
	
	public static void main(String[] args) {
		Map<String, Integer> nombre = new HashMap <String, Integer>();
		nombre.put("Pedro", 23);
		nombre.put("Pepe", 20);
		nombre.put("Alba", 2);
		
		//recorer colecciones
		
		Iterator <Entry<String, Integer>> it = nombre.entrySet().iterator();
		
		while(it.hasNext()) {
			Entry <String, Integer> entry = it.next();
			if()
		}
	}
}
