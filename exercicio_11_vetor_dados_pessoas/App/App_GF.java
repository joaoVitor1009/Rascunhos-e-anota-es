package App;

import java.util.Scanner;

import PessoaGF.PessoaGF;

public class App_GF {

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		int n = tamanho();
		PessoaGF[] pessoas = new PessoaGF[n];
		insirir(pessoas);
		double menor = menorAltura(pessoas);
		double maior = maiorAltura(pessoas);
		double media = mediaAltura(pessoas);
		int homens = qtndHomens(pessoas);
		
		System.out.printf("\nMenor altura: %.2f", menor );
		System.out.printf("\nMaior altura: %.2f" , maior );
		System.out.printf("\nMedia altura F: %.2f", media );
		System.out.println("\nQtnd M: " + homens );
	}
	
	public static int tamanho() {
		System.out.print("Quantas pessoas serao digitadas: ");
		return sc.nextInt();
		
	}
	
	public static void insirir(PessoaGF[] p) {
		for(int i = 0; i<p.length; i++) {
			System.out.printf("Altura da %dº pessoa: ", i+1);
			double altura = sc.nextDouble();
			System.out.printf("Genero da %dº pessoa: ", i+1);
			char genero = sc.next().toUpperCase().charAt(0);
			
			p[i] = new PessoaGF(genero, altura);
			
		}
		
	}
	
	public static double menorAltura(PessoaGF[]p) {
		
		PessoaGF pes = p[0];
		for(int i = 0; i<p.length; i++) {
			if(p[i].getAltura() < pes.getAltura()) {
				pes = p[i];
			}
		}
		return pes.getAltura();
		
	}
	
	public static double maiorAltura(PessoaGF[]p) {
		
		PessoaGF pes = p[0];
		for(int i = 0; i<p.length; i++) {
			if(p[i].getAltura() > pes.getAltura()) {
				pes = p[i];
			}
		}
		return pes.getAltura();
		
	}
	
	public static double mediaAltura(PessoaGF[]p) {
		
		double pes = 0;
		int qtnd = 0;
		for(int i = 0; i<p.length; i++) {
			if(p[i].getGenero() == 'F') {
				pes += p[i].getAltura(); 
				qtnd = i;
			}
		}
		double media = pes/qtnd;
		return media;

}
	
	public static int qtndHomens(PessoaGF[]p) {
		
		
		int qtnd = 0;
		
		for(int i = 0; i<p.length; i++) {
			if(p[i].getGenero() == 'M') {
				qtnd = i;
			}
		}
		
		return qtnd;

}
}
