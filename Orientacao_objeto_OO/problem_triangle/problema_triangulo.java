package problem_triangle;
import java.util.Scanner;

import entidade_triangulo.triangulo; // sempre lembre de importar o arquivo

public class problema_triangulo {
	/*
 ESTE ARQUIVO POSSUI PROBLEMAS RESOLVIDOS COM E SEM ORIENTAÇÃO
 OBJETO
	 */

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {

		/* PROBLEMA TRIANGULO SEM OO
		double a, b, c;
		System.out.println("Insira valores de Triangulo A");
		a = sc.nextDouble();
		b = sc.nextDouble();
		c = sc.nextDouble();
		double x, y, z;
		System.out.println("Insira valores de Triangulo B");
		x = sc.nextDouble();
		y = sc.nextDouble();
		z = sc.nextDouble();

		double p = (a+b+c)/2;
		double p2 = (x+y+z)/2;

		double area = Math.sqrt(p*(p-a)*(p-b)*(p-c));
		double area2 = Math.sqrt(p2*(p-x)*(p-y)*(p-z));

		System.out.printf("Area de triangulo A: %.2f%n", area);
		System.out.printf("Area de triangulo B: %.2f%n", area2);

		if(area > area2) {
			System.out.printf("Maior valor é: %.2f" + " Triangulo A", area );
		}else {
			System.out.printf("Maior valor é: %.2f" + " Triangulo B", area2 );
		} */
		
		

		// PROBLEMA RESOLVIDO USANDO OO APENAS REPRESENTAND O TRIANGULO
		
		/*
		triangulo x, y; // trazendo a classe triangulo para a main
		x = new triangulo(); // instanciar sempre que ser classe, para criar espaço na memoria
		y = new triangulo();

		System.out.println("Insira valores de Triangulo A");
		x.a = sc.nextDouble(); // acessando os atributos da classe triangulo
		x.b = sc.nextDouble();
		x.c = sc.nextDouble();

		System.out.println("Insira valores de Triangulo B");
		y.a = sc.nextDouble(); // fazendo isso cria espaço na memoria e armazena os valores dentro da variavel da classe
		y.b = sc.nextDouble();
		y.c = sc.nextDouble();

		double p = (x.a+x.b+x.c)/2; // acessando os valores armazenados na variavel respectivo ao triangulo criado
		double p2 = (y.a+y.b+y.c)/2;

		double area = Math.sqrt(p*(p- x.a)*(p- x.b)*(p- x.c));
		double area2 = Math.sqrt(p2*(p-y.a)*(p- y.b)*(p- y.c));

		System.out.printf("Area de triangulo A: %.2f%n", area);
		System.out.printf("Area de triangulo B: %.2f%n", area2);

		if(area > area2) {
			System.out.printf("Maior valor é: %.2f" + " Triangulo A", area );
		}else {
			System.out.printf("Maior valor é: %.2f" + " Triangulo B", area2 );
		} 
/*
 LEMBRE SE CLASSE É A DEFINIÇÃO DO TIPO
 OBJETO É A INSTANCIA DA CLASSE
 */
		
		// PROBLEMA TRIANGULO USANDO OO E METODO CALCULO
		
		triangulo x, y; // trazendo a classe triangulo para a main
		x = new triangulo(); // instanciar sempre que ser classe, para criar espaço na memoria
		y = new triangulo();

		System.out.println("Insira valores de Triangulo A");
		x.a = sc.nextDouble(); // acessando os atributos da classe triangulo
		x.b = sc.nextDouble();
		x.c = sc.nextDouble();

		System.out.println("Insira valores de Triangulo B");
		y.a = sc.nextDouble(); // fazendo isso cria espaço na memoria e armazena os valores dentro da variavel da classe
		y.b = sc.nextDouble();
		y.c = sc.nextDouble();
		
		
		double area = x.area(); 	// instaciando o metodo substituimos toda esse codigo grande e que se repete:
		double area2 = y.area();
									/* double p = (x.a+x.b+x.c)/2; // acessando os valores armazenados na variavel respectivo ao triangulo criado
									double p2 = (y.a+y.b+y.c)/2;
									double area = Math.sqrt(p*(p- x.a)*(p- x.b)*(p- x.c));
									double area2 = Math.sqrt(p2*(p-y.a)*(p- y.b)*(p- y.c)); */

		System.out.printf("Area de triangulo A: %.4f%n", area);
		System.out.printf("Area de triangulo B: %.4f%n", area2);

		if(area > area2) {
			System.out.printf("Maior valor é: %.4f" + " Triangulo A", area );
		}else {
			System.out.printf("Maior valor é: %.4f" + " Triangulo B", area2 );
		} 

	}

}
