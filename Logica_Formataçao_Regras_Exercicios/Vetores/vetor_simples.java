package Vetores;

import java.util.Scanner;

public class vetor_simples {

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int n = sc.nextInt(); // representa o tamanho do vetor, sera sempre inserido nos [] final
		// tem que ser int pois as posições d um vetor não pode ser numeros quebrados
		
		double[] vect = new double[n]; // para vetor ha a necessidade de instanciação, informando
		// o tipo de variavel que sera armazenado
		
		for(int i = 0; i<n; i++) {
			vect[i] = sc.nextDouble();
		} // o for deve ser usado para criar um laço de repetição, onde o usario ira digitar os valores
		// e eles serao armazenados no vetor. 
		
		double soma = 0; // para trabalhar com os valores dentro de um vetor, devesse armazenar esse valores
		// em uma variavel e neste caso tevesse que iniciar um for para armazenar os valores na variais
		for (int i = 0; i<n; i++) {
			soma += vect[i];
		}
		
		double media = soma / n;
		
		System.out.printf("Media dos valores: %.2f", media);
		
	}

}
