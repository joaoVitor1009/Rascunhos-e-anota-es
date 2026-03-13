package entidades;

import java.time.LocalDate;
import java.util.LinkedList;

import Enum.Cargo;

public class Funcionario {
	private String nome;
	private Cargo cargo;
	private double SalarioBase;
	private Departamento departamento;

	private LinkedList<ContratoH> contratos = new LinkedList<>();

	public Funcionario() {
	}


	public Funcionario(String nome, 
			Cargo cargo, 
			double salarioBase, 
			Departamento departamento
			) {

		this.nome = nome;
		this.cargo = cargo;
		SalarioBase = salarioBase;
		this.departamento = departamento;
	}


	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	public Cargo getCargo() {
		return cargo;
	}


	public void setCargo(Cargo cargo) {
		this.cargo = cargo;
	}


	public double getSalarioBase() {
		return SalarioBase;
	}


	public void setSalarioBase(double salarioBase) {
		SalarioBase = salarioBase;


	}

	public Departamento getDepartamento() {
		return departamento;
	}


	public void setDepartamento(Departamento departamento) {
		this.departamento = departamento;
	}


	public LinkedList<ContratoH> getContratos() {
		return contratos;
	}


	public void setContratos(LinkedList<ContratoH> contratos) {
		this.contratos = contratos;
	}


	public void addContrato(ContratoH contrato) {
		contratos.add(contrato);
	}

	public void remove(ContratoH contrato) {
		if(pesquisar(contrato)) {
			contratos.remove(contrato);
		} else {
			System.out.println("Contrato não encontrato");
		}
	}

	public boolean pesquisar(ContratoH contrato) {
		for(int i = 0; i<contratos.size(); i++) {
			if(contratos.get(i).getId() == contrato.getId() ) {
				return true;
			}
		}
		return false;
	}
	
	public void listar() {
		
			if (contratos.isEmpty()) {
				System.out.println("Não tem contratos");
				return;
			}
				for(ContratoH x : contratos) {
				System.out.println(x);
				}
		}
	
	public double calculo(Integer ano, Integer mes) {
		double f = 0.0;
		for(ContratoH y : contratos) {
			if (y.getData().getYear() == ano && y.getData().getMonthValue() == mes) 
				f += y.Total();	
		} 
		if (f > 0) {
			f += SalarioBase;
		}
		return f;
	}


	@Override
	public String toString() {
		return "Funcionario [\n nome= " + nome + ", \ncargo= " + cargo + ", \ndepartamento= " + departamento.getNome();
	}


}
