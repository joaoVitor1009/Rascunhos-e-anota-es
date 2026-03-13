package Retangulo;

public class Retangulo {
	public double altura;
	public double largura;


	public double Area() {
		return altura * largura;
	}

	public double Perimetro() {
		return 2*(altura + largura);
	}

	public double Diagonal() {
		double A = Math.pow(altura, 2);
		double L = Math.pow(largura, 2);

		return Math.sqrt(A+L);
	}

	public String toString() {
		return "Area = " + Area() 
		+ "\nPerimetro = " + Perimetro() 
		+ "\nDiagonal = " + Diagonal();
	}
}
