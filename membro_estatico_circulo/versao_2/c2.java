package versao_2;

import java.util.Scanner;

import versao_2_calculadora.calculadora;

public class c2 {

static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Insira radio: ");
		double radio = sc.nextDouble();
		calculadora circ = new calculadora(); // como a classe calculadora, seus metodo estão sem static
		// na main é obrigado a instaciar o objeto circ recebendo os valores a classe calculadora
		
		double c = circ.circuferencia(radio);
		
		double v = circ.volume(radio);
		
		System.out.println(c); //circuferencia
		System.out.println(v); //volume
		System.out.println(circ.PI); // valor de PI
	}
	}


