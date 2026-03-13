package versao_2_calculadora;

public class calculadora {
	public  final double PI = 3.1415;
	
	public  double circuferencia(double radio) {
		return 2*PI*radio;
	} 
	
	public double volume(double radio) {
		return 4*PI*radio*radio*radio/3;
	}
}
