package Principal;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import Enum.Cargo;
import entidades.ContratoH;
import entidades.Departamento;
import entidades.Funcionario;

public class Principal {
	static Scanner sc = new Scanner(System.in);
	static Funcionario func;
	static Departamento d;
	public static void main(String[] args) {
		int opção = -1;

		while(opção != 0) {

			opção = menu();

			switch(opção) {
			case 1:
				funcionario();
				break;
			case 2:
				System.out.println("Quantos contratos o funcionario tem? ");
				int qntd = sc.nextInt();
				contratos(qntd);
				break;
			case 3:
				System.out.println("Insira Id de Contrato que deseja remover: ");
				int u = sc.nextInt();
				remover(u);
				break;

			case 4:
				listar();
				break;

			case 5:
				calcularContrato();
				break;

			}

		}
		opção = menu();
	}

	public static int menu() {

		System.out.println("===Cadastro===");
		System.out.println("1. Cadastrar Funcionario");
		System.out.println("2. Add Contrato");
		System.out.println("3. Remover Contrato");
		System.out.println("4. Listar Contratos");
		System.out.println("5. Calcular Valor de Contrato");
		System.out.println("0. Sair");
		return sc.nextInt();

	}

	public static void funcionario() {
		System.out.println("Insira nome: ");
		sc.nextLine();
		String nome = sc.nextLine();
		System.out.println("Insira Cargo: ");
		Cargo c = Cargo.valueOf(sc.next());
		System.out.println("Insira Salario: ");
		double salario = sc.nextDouble();
		System.out.println("Insira Departamento: ");
		Departamento d = new Departamento(sc.next());
		func = new Funcionario(nome, c, salario,d);
		System.out.println("Cadastrado com Sucesso");

	}

	public static void contratos(int qntd) {
		for(int i = 0; i<qntd; i++) {
			System.out.println("Insira contrato #" + (i+1));
			System.out.print("Data do contrato (DD/MM/YYYY): ");
			DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDate data = LocalDate.parse(sc.next(), fmt);
			System.out.print("\nInsira valor hora: ");
			double valorH = sc.nextDouble();
			System.out.print("\nInsira Duração do contrato: ");
			double hora = sc.nextDouble();
			func.addContrato(new ContratoH(data, valorH, hora));
		}

	}

	public static void remover(int id) {
		for(ContratoH da : func.getContratos()) {
			if (da.getId() == id) {
				func.remove(da);
			}
		}

	}


	public static void listar() {
		func.listar();
	}

	public static void calcularContrato() {

		System.out.println("Insira mes e ano para calcular lucro do contrato(MM/YYYY): " );
		DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("MM/yyyy");
		YearMonth data1 = YearMonth.parse(sc.next(), fmt1);
		double f = func.calculo(data1.getYear(), data1.getMonthValue());

		System.out.println(func + " Valor total: " + f + "\n]");
	}

}

