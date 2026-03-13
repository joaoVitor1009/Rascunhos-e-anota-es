package loja_sobrecarga;

import java.util.Scanner;

import loja_sobrecarga_produto.Produto;

public class App_loja {
	static Scanner sc = new Scanner (System.in);
	public static void main(String[] args) {
	
	//	Produto produto = new Produto(); construtor padrão usado para iniciar tudo como 0
		
	 // System.out.println(produto);
		
		System.out.println("== REGISTRAR PRODUTO ==");
		
		System.out.print("Nome: ");
		String nome = sc.nextLine(); // para enviar dados para os atributos da classe, inicie variaveis comuns e manda elas para o contrutor
		System.out.print("Preço: ");
		double preço = sc.nextDouble();
		Produto p = new Produto(nome, preço); // usando o construtor não se precisa instanciar
		// os atributos da classe
		// veja que esse construtor é o da sobrecarga 
		
		System.out.println();
		System.out.println(p);
		
		System.out.println();
		System.out.println("Insira quantos produtos a mais gostaria de armazenar" );
		int qtd = sc.nextInt();
		p.addProduto(qtd);
		
		System.out.println(); // quebra de linha
		System.out.println("ATUALIZADO: \n" + p); // esse \n quebra linha
		
		System.out.println();
		System.out.println("Insira quantos produtos gostaria de descartar" );
		qtd = sc.nextInt();
		p.removerProduto(qtd);
		
		System.out.println(); // quebra de linha
		System.out.println("ATUALIZADO: \n" + p); // esse \n quebra linha
		
		sc.close();
		
	}

}
