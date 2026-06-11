package com;

public class Main {
	public static void main(String[] args) {
		System.out.println("inicio");
		
		String numero_str = "s";
		
		System.out.println(numero_str+1);
		try {
		Integer numero = Integer.parseInt(numero_str);
		System.out.println(numero+1);
		}catch(Exception ex){
			System.out.println("no es un número");
		}
		
		System.out.println("fin");
	}
}
