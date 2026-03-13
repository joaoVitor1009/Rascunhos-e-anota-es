package Vetores;

import java.util.Scanner;

public class exercicio_2 {

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
	
	int n = sc.nextInt();
	
	int[] valores = new int[n];
	
	for(int i = 0; i<valores.length; i++) {
		System.out.println("Digite um numero: ");
		valores[i] = sc.nextInt();
		
	}
	System.out.print("Valores: ");
	for(int i = 0; i<valores.length; i++) {
		System.out.printf(" %d ",valores[i]);
	}
	
	double a = 0;
	for(int i = 0; i<valores.length; i++) {
		a += valores[i];
	}
	
	double media = a/n;
	System.out.println();
	System.out.println("soma: " + a);
	System.out.println("media: "+ media);
	}

}
