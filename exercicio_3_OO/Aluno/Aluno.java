package Aluno;

public class Aluno {
public String nome;

public double nota;

public double notaFinal(double n1, double n2, double n3) {
	 return nota = n1 + n2 + n3;

}

public String status() {
	if (nota >= 60 && nota <= 100) {
		return "APROVADO";
	} else if (nota > 100) {
		return "VALORES INSERIDOS INVALIDOS";
	} else {
		return "REPROVADO";
	}
}
public double diferença() {
	return nota = 60 - nota;
}
public String toString() {
	return "FINAL NOTA: " + nota
			+ "\n"
			+ status();
			
	
}


}

