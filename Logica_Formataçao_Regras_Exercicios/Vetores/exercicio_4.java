package Vetores;

import java.util.Scanner;

public class exercicio_4 {
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.print("Quantos numeros seram digitados: ");
		int n = sc.nextInt();
		
		int[] pares = new int[n];
		
		for(int i = 0; i<pares.length; i++) {
			System.out.print("digite um numero: ");
			pares[i] = sc.nextInt();
		}
		
		int nu = 0;
		System.out.println("Numeros pares");
		for(int i = 0; i<pares.length; i++) {
			if(pares[i] % 2 == 0) {
				System.out.printf("%d ", pares[i]);
				nu += 1;
			}
			
		}
		System.out.println("\nQuantidade de pares: " + nu);
			
		
		
	}

}
