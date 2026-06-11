package ies.camas.es;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ejercicio7 {

	public static void main(String[] args) {
		List<Alumnos> alumnos = new ArrayList<Alumnos>(
				List.of(new Alumnos(7, "Alba"), new Alumnos(4, "Ruben"), new Alumnos(5, "Pedro")));
	
	System.out.println(alumnos.size());
	System.out.println(alumnos);
	alumnos.sort(Comparator.comparing(Alumnos::getNota));
	System.out.println(alumnos);
	}

}
