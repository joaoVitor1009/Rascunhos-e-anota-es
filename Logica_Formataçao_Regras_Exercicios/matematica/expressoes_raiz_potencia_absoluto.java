package matematica;

public class expressoes_raiz_potencia_absoluto {

	public static void main(String[] args) {

		double a = 16.0;
		double b = 5.0;
		double c = -5.0;
		double d, f, g;

		d = Math.sqrt(a); // raiz quadrada
		f = Math.pow(b, 2); // potencia
		g = Math.abs(c); // absoluto, tirar o sinal de negativo

		System.out.println(d);
		System.out.println(f);
		System.out.println(g);

		// exercicio equação 2º grau
		System.out.println("");
		double h, i, j;
		h = 2.0;
		i = -6.0;
		j = 12.0;

		double delta, delta2;

		delta =  -4 * Math.pow(i, 2.0) * h * j;

		delta2 = Math.abs(delta);

		double x1, x2;

		x1 = (-i + Math.sqrt(delta2)) / (2 * h);
		x2 = (-i - Math.sqrt(delta2)) / (2 * h);

		System.out.printf("%.1f%n%.1f%n", x1, x2);

	}
}