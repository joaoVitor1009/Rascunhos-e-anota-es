package App;

import java.util.ArrayList;
import java.util.Scanner;

import Funcionarios.Funcionarios;

public class App_funcionarios {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Funcionarios a = new Funcionarios();

		ArrayList<Funcionarios> func = new ArrayList<>();

		System.out.println("Quantos funcionarios seram cadastrados: ");
		int n = sc.nextInt();
		for (int i = 0; i < n; i++) {
			System.out.printf("\nFuncionario %d", i + 1);
			System.out.println();
			System.out.print("Digite o id: ");
			int id = sc.nextInt();
			System.out.print("Digite primeiro nome: ");
			String nome = sc.next();
			System.out.print("Digite o salario: ");
			double salario = sc.nextDouble();
			func.add(id,new Funcionarios(id, nome, salario));
		}

		System.out.print("\nInsira o id do funcionario que deseja: ");
		int id = sc.nextInt();

	
			
		/*for (Funcionarios i : func) {
			if (id == i.getId()) {
				System.out.print("Insira a porcentagem de aumento: ");
				porc = sc.nextDouble();
				
				i.setSalario(porc);
				System.out.println("\n===AUMENTADO COM SUCESSO===");
			} 
			}*/
		// para localizar ou alterar um elemento dentro de um vetor que recebe
		// uma classe, adicione o elemento desejado em uma instancia que recebe null
		// posteriormente faça as alterações que precisa.
		
		Funcionarios funcionarioencontrado = null;
		
		for(Funcionarios f : func) {
			if(id == f.getId()) {
				funcionarioencontrado = f;
			}
		}
		
		if(funcionarioencontrado != null) {
			System.out.print("Insira a porcentagem: ");
			double porc = sc.nextDouble();
			funcionarioencontrado.setSalario(porc);
			System.out.println("\n===AUMENTADO COM SUCESSO===");
		} else {
			System.out.println("funcionario não encontrado");
		}
		
		


		System.out.println("\nlista dos funcionarios");
		for (Funcionarios i : func) {
			System.out.println("id: " + i.getId());
			System.out.println("nome: " + i.getName());
			System.out.printf("Salario: %.2f\n", i.getSalario());

		}

	}
	// exercicio incompleto, falta finalizar ordenação
}


