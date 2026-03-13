package loja_exercicio;

import java.util.Scanner;

import entidade_loja_exercicio.Produto;

public class App_loja {
	static Scanner sc = new Scanner (System.in);
	public static void main(String[] args) {
	
		Produto p = new Produto();
		
		System.out.println("== REGISTRAR PRODUTO ==");
		
		System.out.print("Nome: ");
		p.nome = sc.nextLine();
		System.out.print("Preço: ");
		p.preço = sc.nextDouble();
		System.out.print("Quantidade: ");
		p.quantidade = sc.nextInt();
		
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
