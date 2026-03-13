package App;

import java.util.Scanner;

import ConversorDollar.ConversorDollar;


public class App {

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("Qual é o preço do dollar atualmente?");
		ConversorDollar.price = sc.nextDouble();
		System.out.println("Quantos dollares vão ser comprados?");
		double d = sc.nextDouble();
		ConversorDollar.Dollar(d);
		
		System.out.println("Convertido para real: " + ConversorDollar.resultado());
		
		
		
	}

}
