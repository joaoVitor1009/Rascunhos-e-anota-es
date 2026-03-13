package repetição;

import java.util.*;
public class _while_exercicios {
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {

		// exercicio 1

		/*System.out.println("Digite a senha ");

		int senha = 2002;
		int digite = 0;

		while (digite != senha) {
				digite = sc.nextInt();
				if (digite != senha ) {
					System.out.println("senha invalida");
			}
		}
		System.out.println("acesso permitido");*/

		// exercicio 2

		/*System.out.println("Digite os pontos");
		int x = 1, y = 1;

		while (x != 0 && y != 0) {
			x = sc.nextInt();
			y = sc.nextInt();
			if (x > 0 && y > 0) {
			System.out.println("primeiro");

		} else if (x < 0 && y < 0 ) {
			System.out.println("quarto");
		} else if (x < 0 && y > 0) {
			System.out.println("terceiro");

		}else if (x > 0 && y < 0) {
			System.out.println("segundo");
		}
	}
		sc.close();*/

		// exercicio 3

		System.out.println("digite");

		int alcool = 0, gasolina = 0, diesel = 0;
		int x = 0;

		while (x != 4) {
			x = sc.nextInt();
			switch (x) {
			case 1:
				alcool += 1;
				break;
			case 2:
				gasolina += 1;
				break;
			case 3:
				diesel += 1;
				break;
			case 4: 
				System.out.println("Alcool: " + alcool);
				System.out.println("gasolina: " + gasolina);
				System.out.println("diesel: " + diesel );
				System.out.println("muito obrigado");
				sc.close();
				break;
			default:
				System.out.println("digite um valor valido");
			}
		}
	}
}