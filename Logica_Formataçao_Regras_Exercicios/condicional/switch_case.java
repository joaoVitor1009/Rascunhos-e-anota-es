package condicional;

import java.util.Scanner;

public class switch_case {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println(" Digite o numero do dia da semana");

		int dia = sc.nextInt();

		switch (dia) {
		case 1:
			System.out.println("segunda");
			break;
		case 2:
			System.out.println("terça");
			break;
		case 3:
			System.out.println("quarta");
			break;
		case 4:
			System.out.println("quinta");
			break;
		case 5:
			System.out.println("sexta");
			break;
		case 6:
			System.out.println("sabado");
			break;
		case 7:
			System.out.println("domingo");
			break;

		default:
			System.out.println("invalido");

		}

	}

}
