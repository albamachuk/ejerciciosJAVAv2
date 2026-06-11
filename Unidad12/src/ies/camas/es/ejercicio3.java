package ies.camas.es;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ejercicio3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		List<Alumnos> lista = new ArrayList<Alumnos>();

		Alumnos a1 = new Alumnos("Pepe", 5);
		Alumnos a2 = new Alumnos("Pepa", 6);
		Alumnos a3 = new Alumnos("Pepu", 7);
		Alumnos a4 = new Alumnos("Pepo", 4);

		lista.add(a1);
		lista.add(a2);
		lista.add(a3);
		lista.add(a4);
		for (int i = 0; i < lista.size(); i++) {
			if (lista.get(i).getNota() >= 5) {
				System.out.println(lista.get(i));
			}
		}

		double media = media(lista);
		System.out.println("Meida: " + media);

	}

	private static double media(List<Alumnos> lista) {
		double suma = 0;
		for (Alumnos alum : lista) {
			suma = +alum.getNota();

		}

		return suma / lista.size();
	}
}
