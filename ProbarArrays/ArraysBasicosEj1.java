
//1. Introduce una serie de números reales en un array unidimensiaonal y visualiza un orden inverso por pantallas lo elementos

package ProbarArrays;

import java.util.Scanner;

public class ArraysBasicosEj1 {
	
	 public static void main(String[] args)  {
		 
		 Scanner sc = new Scanner(System.in);
		 

		 int[] NumerosReales = new int[10];
		 
		 
		 for (int i = 0; i < NumerosReales.length; i++) {
			 
			 
			System.out.println("Introduce 10 numeros");
			NumerosReales[i] = sc.nextInt();	
		 }
		 System.out.println("El orden inverso introducido es: ");
		
		 for (int i = NumerosReales.length; i>=0; i--) {
			 
			 System.out.println(+ NumerosReales[i]);
		 }
		 
		 
	 }
	

}
