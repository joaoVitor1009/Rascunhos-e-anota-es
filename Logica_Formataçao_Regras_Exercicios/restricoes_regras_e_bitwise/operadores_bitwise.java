package restricoes_regras_e_bitwise;
import java.util.*;
public class operadores_bitwise {

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		
		
		
		/* operadores bitwise são operadores que trabalham com verdadeiro ou falso bit a bit
	 como diz o nome, nele 0 vale como falso e 1 vale como verdadeiro, ele trabalha com numeros
	 faz a operação como se eles fossem binarios e mostra o resultado, exemplo:
		 */
		
		
		int v = 85;
		int y = 29;

		System.out.println(v & y);
		System.out.println(v | y);
		System.out.println(v ^ y);
		System.out.println(); // quebrar linha 
		
		
		/* 
		 estes são os tres sinais destas operações o & equivale a E, pesquise no google para saber o resultado
		 de cada caso/comparação de V e F da quando o operador é E, o l equivale ao OU, o ^ também é OU mas
		 quando as condições, ambas se apresentam como verdadeiras ou falsas o resultado sempre sera FALSO. 
				 */

		
		// ONDE SE USAR EXEMPLO E EXPLICAÇÃO NO FINAL

		int mask = 0b00100000; /* para se declarar numeros binarios no java, coloque 0b na frente
		logo em seguida o numero binario de 8 digitos ou mais,neste caso vale 32 */

		int n = sc.nextInt();

		if ((n & mask) != 0 ) { 
			System.out.println("o sexto bit é verdadeiro/1");

		} else {
			System.out.println("o sexto bit é falso/0");
		}
		/* este tipo de operador serve pra testar rede ou ip, usando ele como mascara vc pode 
		 * identificar uma rede, verificando ela bit por bit, como no exemplo a cima
		 */
	}
}
