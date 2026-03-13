package repetição;

import java.util.*;

public class _for {
	static Scanner sc = new Scanner (System.in);
	public static void main(String[] args) {
		int n = sc.nextInt();
		
		int soma = 0;
		for (int i = 0; n > i; i++) {
			int x = sc.nextInt();
			soma += x;
			
			
		}
		System.out.println(soma);
		
		
	}

}
