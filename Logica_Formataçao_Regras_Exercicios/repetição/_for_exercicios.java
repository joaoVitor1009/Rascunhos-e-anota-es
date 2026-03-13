package repetição;

import java.util.Scanner;

public class _for_exercicios {
	
 static Scanner sc = new Scanner (System.in);
;	public static void main(String[] args) {
		
		/*int x = sc.nextInt();
		
		int resto = x % 2;
		if (resto >= 1) {
			
		for (int i = 1; i <= x; i += 2) {
			System.out.println(i);
		} 
			
		}else if (resto == 0 ) {
		for (int i = 1; i<=x; i+= 2) {
			System.out.println(i);
		}
		}*/
	
			//exercicio 2
	
		/*int n = sc.nextInt();
		
		int in = 0;
		int out = 0;
		
		for (int i = 1; i <= n; i++) {
			int x = sc.nextInt();
			if (x > 5 && x < 20) {
				in = in + 1;
			} else {
				out = out + 1;
			}
		}
		System.out.println(in);
		System.out.println(out);*/
	
			//exercicio 3
	
		double n = sc.nextInt();
		
		
		
		for (int i = 0; i <= n; i++) {
			
			
			double p = sc.nextDouble();
			double s = sc.nextDouble();
			double t = sc.nextDouble();
			
			double media = (p*2 + s*3 + t*5)/10;
			
			System.out.println(media);
				
		}
	}
}
