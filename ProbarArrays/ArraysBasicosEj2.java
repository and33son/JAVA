//Intercambia todos los valores de un array. El que está en la posicion 1(0) que pase a la posicion última (N-1), en la 2 a la penultima y asi sucesivamente

package ProbarArrays;

import java.util.Scanner;

public class ArraysBasicosEj2 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		
		int [] Valores = new int[10];
		
		for(int i = 0; i > Valores.length; i++) {
			
			System.out.println("Introduce 10 valores: ");
			Valores[i] = sc.nextInt();
			
		}
		
		for (int i = 0; i<Valores.length; i++) {
			
			int c = Valores[i];
			Valores[i]= Valores[Valores.length-1-i];
			Valores[10]=Valores[Valores.length-1-i];
			
			
		}
		
		
		
	}

}
