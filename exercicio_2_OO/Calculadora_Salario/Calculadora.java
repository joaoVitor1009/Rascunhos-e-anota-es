package Calculadora_Salario;

import java.util.Scanner;

import Funcionario.Funcionario;

public class Calculadora {
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		Funcionario f = new Funcionario();
		System.out.print("Nome: ");
		
		f.Nome = sc.nextLine();
		
		System.out.print("Salario Bruto: ");
		
		f.salarioBruto = sc.nextDouble();
		
		System.out.print("Taxa: ");
		
		f.Taxa = sc.nextDouble();
		
		System.out.println("Funcionario: " + f.Nome +", " + "$" + f.salarioLiquido());
		
		System.out.print("Qual porcentagem deseja incrementar ao salario?");
		double t = sc.nextDouble();
		f.adicionarSalario(t);
		
		System.out.println(f);
		
	}

}
