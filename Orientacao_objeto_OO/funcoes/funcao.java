package funcoes;
import java.util.*;
public class funcao {
	static Scanner sc = new Scanner(System.in);


	public static void main(String[] args) {

		System.out.println("Insira tres numeros: ");
		int a, b, c;
		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();

		int maior = M(a, b, c);

		mostrar(maior);

		sc.close();
	}

	public static int M(int a, int b, int c) {
		int aux;
		if (a > b && a > c) {
			aux = a;
		} else if (b > c) {
			aux = b;
		} else {
			aux = c;
		}
		return aux;
	}
	
	public static void mostrar(int maior ) {
		System.out.println("Maior é: " + maior);
	}
}
