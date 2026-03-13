package versao_3_calculadora;

public class calculadora {
	public static final double PI = 3.1415;
	
	public static double circuferencia(double radio) {
		return 2*PI*radio;
	} 
	
	public static double volume(double radio) {
		return 4*PI*radio*radio*radio/3;
	}
}
