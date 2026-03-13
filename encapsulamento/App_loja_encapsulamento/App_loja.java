package App_loja_encapsulamento;

import java.util.Scanner;

import Produto_encapsulamento.Produto;

public class App_loja {

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		Produto p = new Produto(); // pode se instanciar para usar o toString por mais que os atributos sejam static e metodos também
		
		System.out.println("Insira nome produto: ");
		Produto.setName(sc.nextLine());
		System.out.println("Insira preço: ");
		Produto.setPrice(sc.nextDouble());
		System.out.println("Insira quantidade: ");
		Produto.addEstoque(sc.nextInt());
		System.out.println(p);
		System.out.println("Quantos adicionar: ");
		Produto.addEstoque(sc.nextInt());
		System.out.println("Quantos remove: ");
		Produto.removeEstoque(sc.nextInt());
		System.out.println("===ATUALIZADO==\n" + p);
		
		
	}

}
