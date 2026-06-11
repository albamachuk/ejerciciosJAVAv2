package ies.camas.es;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ejercicio5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Map<String, Integer> recuento = new HashMap<String, Integer>();
		List<Map.Entry<String,Integer>> lista = new ArrayList<>(map.entrySet());
		lista.sort((a, b) -> b.getValue() - a.getValue());
		
		 try (BufferedReader br = new BufferedReader(new FileReader("ejercicio5.txt"))){
		
			 String linea;
			 String[] palabras;

				while((linea = br.readLine()) != null){
				  palabras = 
				}
				br.close();
				} catch (IOException e) {
					System.out.println(e.getLocalizedMessage());
		 }
		
			
		}
}
