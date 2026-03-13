package Matiz;

import java.util.Scanner;

public class matiz {

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		
		System.out.println("Insira tamanho da matriz");
		int n = sc.nextInt();
		
		int[][] mat = new int[n][n]; // para se declarar matriz bidimensional se abre dois [], para mais
		// dimensões se abre mais [] 
		System.out.println("Valores: ");
		for(int i = 0; i<mat.length; i++) {
			// para inserir ou percorrer a atriz devesse abrir fors de acordo com suas dimensões, o for de fora
			// ou primeiro for percorre as linhas
			
			for(int j = 0; j<mat[i].length; j++) {
				// for de dentro ou o segundo for, percorre as colunas
				
				mat[i][j] = sc.nextInt(); // inserir nas linhas da matriz, passa por cada unidade da linha de acordo,
				// com a coluna
			}
		}
		System.out.print("Numeros da diagonal principal: ");
		for(int i = 0; i<n; i++) {
			System.out.print(mat[i][i] + "  ");
		}
		
		int negative = 0;
		for (int i = 0; i<mat.length; i++) {
			for (int j = 0; j<mat[i].length; j++) {
				// length no for de dentro se declara assim para determinar a quantidade de colunas
				if (mat[i][j]< 0) {
					negative++;
				}
			}
		}
		System.out.println("\nNegativos: " + negative);

	}
}
	
