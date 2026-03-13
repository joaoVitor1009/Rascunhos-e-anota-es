package Vetores;

import java.util.Scanner;

public class exercicio_7 {

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n = sc.nextInt();
		int[] vect = new int[n];
		int[] vect2 = new int[n];
		
		System.out.println("Valores vetor 1: ");
		for(int i = 0; i<n; i++) {
			vect[i] = sc.nextInt();
		}
		System.out.println("Valores vetor 2: ");
		for(int i = 0; i<n; i++) {
			vect2[i] = sc.nextInt();
		}
		System.out.println("Vetor resultante");
		int[] vect3 = new int[n];
		for(int i = 0; i<n; i++) {
			vect3[i] = vect[i] + vect2[i];
			System.out.println(vect3[i]);
		}
	
		
		
	}

}
