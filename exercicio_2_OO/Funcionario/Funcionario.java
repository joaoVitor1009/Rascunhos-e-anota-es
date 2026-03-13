package Funcionario;

public class Funcionario {
	public String Nome;
	public double salarioBruto;
	public double Taxa;
	
	
	public double salarioLiquido() {
		return salarioBruto - Taxa;
	}
	
	public void adicionarSalario(double porcentagem) {
		
		
	salarioBruto = salarioBruto * (porcentagem/100) + salarioLiquido();
		
	}
	
	public String toString() {
		return "Atualizado: " + Nome 
				+ ", $" 
				+ salarioBruto;
	}
}
