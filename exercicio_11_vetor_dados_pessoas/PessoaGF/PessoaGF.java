package PessoaGF;

public class PessoaGF {
private char Genero;
private double Altura;

public PessoaGF(char genero, double altura) {
	
	Genero = genero;
	Altura = altura;
}

public char getGenero() {
	return Genero;
}

public void setGenero(char genero) {
	Genero = genero;
}

public double getAltura() {
	return Altura;
}

public void setAltura(double altura) {
	Altura = altura;
}



}
