package Vetores;

import java.util.Scanner;

public class exercicio_8 {

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.print("Quantos elementos vai ter o vetor: ");
		int n = sc.nextInt();
		
		double[] vect = new double[n];
		
		for(int i = 0; i<n; i++) {
			System.out.print("digite um numero: ");
			vect[i] = sc.nextDouble();
		}
		double soma = 0;
		
		for (int i = 0; i<n; i++) {
			soma+= vect[i];
		}
		
		double media = soma/n;
		System.out.printf("Media dos valores: %.3f\n", media);
		
		for (int i = 0; i<n; i++) {
			if(vect[i]< media) {
				double c = vect[i];
				System.out.println(c);
			}
		}
		
		
	}

}
