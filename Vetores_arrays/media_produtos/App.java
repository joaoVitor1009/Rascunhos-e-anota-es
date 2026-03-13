package media_produtos;

import java.util.Scanner;

import Produto.Produto;

public class App {

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n = sc.nextInt(); // sempre inicie quantas posições tera o vetor
		
		Produto[] produto = new Produto[n]; // para usar com classes, instancie a propria classe como vetor
		
		for (int i = 0; i<produto.length; i++) {
			String nome = sc.nextLine();
			sc.nextLine(); // limpar buffer 
			double price = sc.nextDouble();
			produto[i] = new Produto(nome, price);
		} // veja que para criar o produto novo, usou se o construtor, passando para as posições os atributos
		// veja que usou se o i para em casa posição alocar um produto, laço de repetição 
		
		double soma = 0;
		for (int i = 0; i<produto.length; i++) { // length é o tamanho do vetor, da na mesma usar ele ou a variavel que informa o tamanho do vetor
			soma += produto[i].getPreço();
		} // usou se o getpreço para pegar os preços e o i para criar a repetição de consulta
		
		double media = soma / n;
		
		System.out.printf("Media dos preços: %.2f", soma );
	}

}
