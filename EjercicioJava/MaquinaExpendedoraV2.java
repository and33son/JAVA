package EjercicioJava;

import java.util.Scanner;

public class MaquinaExpendedoraV2 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int opcion = -1;
		int contador = 0;
		int a=0,b=0,c=0,d=0,e=0,f=0;

		double total = 0;
		double precio = 0;

		String producto = "";

		do {

			System.out.println("=================================");
			System.out.println("       MÁQUINA EXPENDEDORA       ");
			System.out.println("=================================");
			System.out.println("1. AGUA					- 1.00 $");
			System.out.println("2. Refresco				- 1.50 $");
			System.out.println("3. ZUMO					- 1.80 $");
			System.out.println("4. PATATAS				– 1.20 $");
			System.out.println("5. CHOCOLATE			- 1.00 $");
			System.out.println("0. SALIR");

			System.out.println("Elige una opcion");

			opcion= sc.nextInt();

				switch (opcion) {

				case 1:
					producto = "AGUA";
					precio = 1.00;
					a=a+1;
					break;
				case 2:
					producto = "REFRESCO";
					precio = 1.50;
					b=b+1;
					break;
				case 3:
					producto = "ZUMO";
					precio = 1.80;
					c=c+1;
					break;
				case 4:
					producto = "PATATAS";
					precio = 1.20;
					d=d+1;
					break;
				case 5:
					producto = "CHOCOLATE";
					precio = 1.00;
					e=e+1;
					break;
				default:
					System.out.println("Error");
						
				} 

				System.out.println("==============================");
				System.out.println("Producto seleccionado " + producto);
				System.out.printf("Precio del producto: " +precio);
				contador++;
				total += precio;
						

		} while (opcion != 0);
		
		
		System.out.println("================================");
		System.out.println("             TICKET             ");
		System.out.println("================================");

		System.out.println("El total de productos seleccionados son: " +contador);
		System.out.printf("Importe total a pagar: " +total);
		System.out.println("Bye leche de coco");
		
	
		
	}

}
