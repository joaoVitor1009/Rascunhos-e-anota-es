package versao_1;

import java.util.Scanner;

public class c1 {
	
	public static final double PI = 3.1415; // colocando final quer informar que o valor atribuido ao
	// pi não podera ser modificado, ele se mantem constante ate o final.
	
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Insira radio: ");
		double radio = sc.nextDouble();
		
		double c = circuferencia(radio);
		
		double v = volume(radio);
		
		System.out.println(c); //circuferencia
		System.out.println(v); //volume
		System.out.println(PI); // valor de PI
	}
	
	public static double circuferencia(double radio) {
		return 2*PI*radio;
	} // funções na main são obrigadas serem static
	
	public static double volume(double radio) {
		return 4*PI*radio*radio*radio/3;
	}

}
