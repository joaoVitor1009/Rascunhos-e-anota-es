package scanner_e_formatacao;

import java.util.Scanner;

public class casting_e_scanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		//casting seria indicar ao programa o tipo de entrada de dado, veja que B que é uma double esta sendo inserido em um int,
		//o que da inconcruencia de dados, porem inserido (int ) antes da entrada do valor B no int a, houve a conversão, o que permitiu
		//a entrada do valor double na int, isto vale para o contraio tambeém.
		
		double b = 5.0;
		
		int a = (int) b;
		
		// scanner String
		
		Scanner sc = new Scanner(System.in);
		
		String x;
		
		x = sc.next();
		System.out.println("Voce digitou: "+ x);
		
		// scanner Int e Double
		
		int y;
		
		y = sc.nextInt(); //no final substituir int por Double
		System.out.println(y);
		
		// scanner char
		
		char z;
		
		z = sc.next().charAt(0); // .charAt ira pegar apenas o primeiro caracter do que o usuario digitara, 0 representa a primeira posição.
		
		// scanner line 
		
		String d, f, g; // pode se declarar mais de uma variavel dentro de um unico atributo apenas use a ","
	
		
		d = sc.nextLine(); //nextLine serve para ler ate a quebra de linha
		f = sc.nextLine();
		g = sc.nextLine();
		
		System.out.println(d + f + g);
		
		
		//sempre bom fechar o scanner
		sc.close();
	}

}
