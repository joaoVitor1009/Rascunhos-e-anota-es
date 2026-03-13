package App_vetor;

import java.util.Scanner;

import Alturas.Alturas;

public class App_vetor {
	
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		System.out.println("Quantas pessoas serão registradas: ");
		
		int n = sc.nextInt();
		Alturas[] reg = new Alturas[n];
		
		for(int i = 0; i<reg.length; i++) {
			System.out.print("Nome: ");
			String nome = sc.next();
			System.out.print("idade: ");
			int idade = sc.nextInt();
			System.out.print("Altura: ");
			double altura = sc.nextDouble();
			reg[i] = new Alturas(nome, idade, altura);
		}
		
		double a = 0;
		for(int i = 0; i<reg.length; i++) {
			a += reg[i].getAltura();
		}
		
		double media = a/n;
		
		System.out.printf("Media altura: %.2f",  media);

		System.out.println("\nPessoas com menos de 16 anos: ");
		int f = 0;
		for(int i = 0; i<reg.length; i++) {
			if (reg[i].getIdade() < 16) {
				 f += 1;
			}
		}
		double por = (100/n) * f ;
		
		System.out.println(por + "%");
		
	
			
			for(int i = 0; i<reg.length; i++) {
				if(reg[i].getIdade()<16) {
					System.out.println(reg[i].getNome());
					
				}
			}
			
		}
	}




