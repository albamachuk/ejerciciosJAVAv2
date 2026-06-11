package es.iescamas;

import java.io.*;
import java.util.Scanner;

public class ejercicio1 {
    public static void main(String[] args) {
    		Scanner sc = new Scanner (System.in);
    		 DataOutputStream dos = new DataOutputStream(new FileOutputStream("numeros.dat"));

    	        for(int i=1;i<=5;i++){
    	            dos.writeInt(i*10);
    	        }

    	        dos.close();
    	    
    		
    }
}