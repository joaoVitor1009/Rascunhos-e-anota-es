
package matiz_Exercicio;


import java.util.Scanner;


public class matiz_Exercicio{
	
static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		
		System.out.print("Insira qtnd de linhas: ");
		int l = sc.nextInt();
		System.out.print("\nInsira qtnd de colunas: ");
		int c = sc.nextInt();
		
		int [][] matriz = new int[l][c];
		
		System.out.println("Insira os valores");
		
		for(int i = 0; i<matriz.length; i++) {
			for(int j = 0; j<matriz[i].length; j++) {
				matriz[i][j] = sc.nextInt();
				
			}
		}
		
		System.out.println("Insira valor a ser procurado: ");
		int numeroprocurado = sc.nextInt();
	
		for(int i = 0; i<matriz.length; i++) {
			for (int j = 0; j<matriz[i].length; j++) {
				if (numeroprocurado == matriz[i][j]) {
					System.out.println( "Posição: "+i + "," + j);
					if (j > 0) {
						System.out.println("Left: " + matriz[i][j-1]);
					}
					if (i > 0) {
						System.out.println("Up: " + matriz[i-1][j]);
					}
					if (j < matriz[i].length-1) {
						System.out.println("Right: " + matriz[i][j+1]);
					}
					if (i < matriz.length-1) {
						System.out.println("Down: " + matriz[i+1][j]);
					}
				}
			}
				
		}
		
	
	
		
		
	}

}
