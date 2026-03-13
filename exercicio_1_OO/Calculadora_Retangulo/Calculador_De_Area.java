package Calculadora_Retangulo;

import java.util.Scanner;

import Retangulo.Retangulo;

public class Calculador_De_Area {

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("Insira a altura e largura do retangulo: ");
		Retangulo r = new Retangulo();
		r.altura = sc.nextDouble();
		r.largura = sc.nextDouble();
		
		
	   System.out.println(r);

	}

}
