package App;

import java.util.Scanner;

import Pessoa.Pessoa;

public class App_mais_idade {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		int n = tamanho();
		Pessoa[] individuo = new Pessoa[n];
		insiradados (individuo);
		String p = calcularMaisVelho(individuo);
		System.out.println("PESSOA MAIS VELHA: " + p );

	}

	public static int tamanho() {
		System.out.print("Insira quantas pessoas seram cadastradas: ");
		int tamanho = sc.nextInt();
		return tamanho;
	}
	public static void insiradados(Pessoa[] p) {
		for(int i = 0; i<p.length; i++) {
			System.out.printf("Dados da pessoa %d", i+1);
			System.out.print("\nPrimeiro nome: ");
			String nomes = sc.next();
			System.out.print("Idade: ");
			int idade = sc.nextInt();
			p[i] = new Pessoa(nomes, idade);
		}

	}
	public static String calcularMaisVelho(Pessoa[]p) {
		Pessoa maisVelho = p[0]; // considera 
		for(int i =0; i<p.length; i++) {
			if(p[i].getIdade()> maisVelho.getIdade()) {
				
				maisVelho = p[i];

			}
		}
		return maisVelho.getNome();		

	}
}

