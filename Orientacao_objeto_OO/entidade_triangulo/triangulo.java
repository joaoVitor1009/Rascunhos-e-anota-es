package entidade_triangulo;

public class triangulo {

	// ATRIBUTOS OU REPRESENTAÇÃO DO TRIANGULO
	public double a;
	public double b;
	public double c;

	// METODO PARA CALCULAR AREA DO TRIANGULO
	public double area() {
		double p = (a+b+c)/2;
		return Math.sqrt(p*(p-a)*(p-b)*(p-c)); // retornando o resultado direto da area, sem usar variavel

		//	double resultado = Math.sqrt(p*(p-a)*(p-b)*(p-c));
		// pode se usar uma variavel para retornar, no caso return resultado;
	}
}
