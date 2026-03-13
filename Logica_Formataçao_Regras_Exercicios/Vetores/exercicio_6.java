package Vetores;

import java.util.Scanner;

public class exercicio_6 {

	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("quantos numeros você vai digitar");
		int n = sc.nextInt();
		
		double[] maior = new double[n];
		
		for(int i = 0; i<maior.length; i++) {
			System.out.println("Digite um numero: ");
			maior[i] = sc.nextDouble();
		}
		
		double posição = maior[0];
		int nu = 1;
		for(int i = 0; i<maior.length; i++) {
			if(maior[i] > posição) {
				posição = maior[i];
				nu = i + 1;
			}
		}
		System.out.println(posição);
		System.out.println(nu);
		
	}

}
