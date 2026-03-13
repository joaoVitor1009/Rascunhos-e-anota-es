package repetição;

import java.util.*;

public class _while {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner (System.in);

		double n = sc.nextDouble();

		double soma = 0;
		while (n != 0) {
			soma += + n;
			n = sc.nextDouble();

		}
		System.out.println(soma);

	}

}
