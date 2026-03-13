package prova;

import java.util.Scanner;

public class prova {
	static Scanner sc = new Scanner (System.in);
	public static void main(String[] args) {
		int limite = sc.nextInt();
		
		contar (0, limite);
		
		

	}
	public static void contar(int numero, int limite) {
		if (numero <= limite) {
			System.out.println(numero);
		 contar (limite * numero, numero - 1);
		}
	}

}
