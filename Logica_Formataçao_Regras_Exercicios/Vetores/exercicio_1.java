package Vetores;

import java.util.Scanner;

public class exercicio_1 {

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n = sc.nextInt();
		
		int[] valores = new int[n];
		
		for(int i = 0; i<valores.length; i++) {
			valores[i] = sc.nextInt();
		}
		
		
		for(int i = 0; i<valores.length; i++) {
			if (valores[i]< 0) 
			 System.out.println(valores[i]);
			
		}
		
		
		
	}

}
