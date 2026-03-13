package App_banco;

import java.util.Scanner;

import Conta.Conta;

public class banco {

	static Scanner sc = new Scanner (System.in);
	public static void main(String[] args) {
		Conta conta; // para usar a sobrecarga instancia a classe sem usar o new "...", futuramente
		// pode se usar chamado pelo nome instanciado, como abaixo
		
		System.out.println("Insira numero da conta: ");
		int numberCount = sc.nextInt();
		sc.nextLine();
		System.out.println("Insira seu nome: ");
		
		String nome = sc.nextLine();
		
		System.out.println("Deseja fazer deposito inicial? (y/n)");
		
		char op = sc.next().charAt(0);
		
		if (op == 'y'){
		System.out.println("Digite o valor: ");
		double valor = sc.nextDouble();
		conta = new Conta(nome, numberCount, valor, valor);
		} else {
			conta = new Conta(nome, numberCount);
		} // recurso de sobrecarga, ao usuario informar que teria um deposito inicial se iniciou uma conta
		// com 4 atributos, caso não iria iniciar com apenas 2.
		
		
		
		System.out.println(conta);
		
		System.out.println("\nValor de deposito: ");
		conta.Deposity(sc.nextDouble());
		
		System.out.println("\nAtualizado \n" + conta);
		
		System.out.println("\nValor de saque: ");
		conta.Saque(sc.nextDouble());
		
		System.out.println("\nAtualizado \n" + conta);
		
		
		
		
		
		
		
		
		

	}

}
