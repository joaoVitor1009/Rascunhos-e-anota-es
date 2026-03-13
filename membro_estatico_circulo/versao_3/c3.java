package versao_3;

import java.util.Scanner;

import versao_3_calculadora.calculadora;

public class c3 {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Insira radio: ");
		double radio = sc.nextDouble();


		double c = calculadora.circuferencia(radio); // veja que deixando os metodos e atributos de calculadora
		//como static não precisa instanciar um objeto como na versão 2
		// podesse usar diretamente o nome da classe

		double v = calculadora.volume(radio);

		System.out.println(c); //circuferencia
		System.out.println(v); //volume
		System.out.println(calculadora.PI); // valor de PI
	}
}
