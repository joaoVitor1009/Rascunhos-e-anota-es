package condicional;

import java.util.Scanner;

public class exercicios_condicao {

	public static void main(String[] args) {
		
		
		//exercicio 1
		Scanner sc = new Scanner (System.in);
		
		System.out.println("digite um numero");
		int numero = sc.nextInt();
		
		if (numero < 0) {
			System.out.println("negativo");
		} else {
			System.out.println("positivo");
		}
		System.out.println("");
		
		
		//exercicio 2
		
		System.out.println("digite seu numero");
		int p = sc.nextInt();
		
		if ( p % 2 == 0) {
			System.out.println("par");
		} else {
			System.out.println("impar");
		}
		System.out.println("");
		
		//exercicio 3
		
		System.out.println("Digite os numeros");
		double mult, multp;
		mult = sc.nextInt();
		multp = sc.nextInt();
		
		mult = mult/multp;
		
		if(mult % multp == 0 || mult % multp  == 1) {
			System.out.println("são multiplos");
		}else {
			System.out.println("não são multiplos");
		}
		System.out.println("");

		// exercicio 4
		
		int h1, h2, h3;
		System.out.println("Digite hora incio");
		h1 = sc.nextInt();
		System.out.println("Digite hora final");
		h2 = sc.nextInt();
		
		h1 = 24 - h1;
		h2 = h1 + h2;
		h3 = h2 - 24;
		
		if ( h3 > 0 ) {
			
			System.out.println("O jogo durou: " + h3+"hora");

		} else if (h3 < 0 ) {
			h3 = h3 + 24;
			System.out.println(" o jogo durou: " + h3+"hora");
		} else {
			System.out.println("não teve jogo");
		}
		System.out.println("");
		
		//exercicio 5
		
		System.out.println("Digite 1, 2, 3, 4 ou 5");
		int digitado = sc.nextInt();
		System.out.println("Digite a quantidade");
		double estoque = sc.nextInt();
		
		String c = "cachorro_quente";
		String x = "X_salada";
		String x1 = "X_bacon";
		String t = "Torrada";
		String r = "Refrigerante";
		
		if (digitado == 1) {
			System.out.println(c + " " +"R$"+ estoque*4);
		} else if ( digitado == 2) {
			System.out.println(x + " " +"R$"+ estoque*4.50);
		} else if ( digitado == 3) {
			System.out.println(x1 + " " +"R$"+ estoque*5);
		}else if ( digitado == 4) {
			System.out.println(t + " " + "R$"+ estoque*1.50);
		}else if ( digitado == 5) {
			System.out.println(r + " " +"R$"+ estoque*2);
		} else {
			System.out.println("invalido");
		}
		System.out.println("");
		
		//exercicio 6
		
		System.out.println("digite o intervalo");
		double intr = sc.nextDouble();
		double n, m, o, y;
		n = 25;
		m = 50;
		o = 75;
		y = 100;
		
		if (intr >= 25 && intr < 50 ) {
			System.out.println("intervalo " + "("+ n + "," + m +")");
		} else if (intr >= 50 && intr < 75 ) {
			System.out.println("intervalo " + "("+ m + "," + o +")");
		} else if (intr >= 75 && intr <= 100 ) {
			System.out.println("intervalo " + "("+ o + "," + y +")");
		}else {
			System.out.println("intervalo invalido");
			
		}
		System.out.println("");
		
		//exercicio 7
		
		double q1, q2, q3, q4;
		System.out.println("digite o numero 1");
		q1 = sc.nextDouble();
		System.out.println("digite o numero 2");
		q2 = sc.nextDouble();

		if (q1 > 0 && q2 > 0) {
			System.out.println("q1");
		} else if (q1 < 0 && q2 > 0) {
			System.out.println("q4");
		} else if (q1 > 0 && q2 < 0) {
			System.out.println("q2");
		} else if (q1 == 0 && q2 == 0) {
			System.out.println("origem");
		} else {
			System.out.println("q3");
		}
		System.out.println("");
		
		//exercicio 8
		
		System.out.println("Digite seu salario");
		double salario, conta;
		salario = sc.nextDouble();
		
		
		if (salario >= 2000 ) {
			
			salario = 0.08 * salario;
			System.out.printf("desconto sera de %.2f%n", salario);
		} 
		else if (salario >= 3000) {
			salario = 0.18 * salario;
			System.out.printf("desconto sera de %.2f%n", salario);
		}
		else if (salario >= 4500) {
			salario = 0.28 * salario;
			System.out.printf("desconto sera de %.2f%n", salario);
		}
		else {
			System.out.println("isento");
		}
	}

}	

	


