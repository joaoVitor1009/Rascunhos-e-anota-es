package Calculadora_media;

import java.util.Scanner;

import Aluno.Aluno;

public class Calculadora {

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		
		Aluno L = new Aluno();
		System.out.println("Insira seu nome: ");
		L.nome = sc.nextLine();
		
		System.out.println("Insira suas notas");
		double a, b, c;
		a = sc.nextDouble();
		b = sc.nextDouble();
		c = sc.nextDouble();
		
		L.notaFinal(a, b, c);
		
		if (L.nota > 60) {
		System.out.println(L);
		} else {
			System.out.println(L + "\nQuanto falta: " + L.diferença());
		}
	}

}
