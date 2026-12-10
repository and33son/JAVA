package EjercicioJava;

import java.util.Scanner;

public class MaquinaExpendedora {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int opcion = -1;
		int contador = 0;
		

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

			//
			if (sc.hasNextInt()) {
				opcion = sc.nextInt();
			} else
				sc.next();
			opcion = -1;
			//

			if (opcion >= 1 && opcion <= 5) {

				//

				switch (opcion) {

				case 1:
					producto = "AGUA";
					precio = 1.00;
					break;
				case 2:
					producto = "REFRESCO";
					precio = 1.50;
					break;
				case 3:
					producto = "ZUMO";
					precio = 1.80;
					break;
				case 4:
					producto = "PATATAS";
					precio = 1.20;
					break;
				case 5:
					producto = "CHOCOLATE";
					precio = 1.00;
					break;

				}

				System.out.println("==============================");
				System.out.println("Producto seleccionado " + producto);
				System.out.printf("Precio del producto: %.2f €%n", precio);
				contador++;
				total += precio;

			} else if (opcion != 0) {

				System.out.println("MAL, prueba otra vez");
			}

		} while (opcion != 0);
		
		System.out.println("================================");
		System.out.println("             TICKET             ");
		System.out.println("================================");

		System.out.println("El total de productos seleccionados son: " +contador);
		System.out.printf("Importe total a pagar %.2f €%n " +total);
		System.out.println("Bye leche de coco");
		

	}

}
