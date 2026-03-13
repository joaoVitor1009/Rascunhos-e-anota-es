package Conta;

public class Conta {

	private String nameHolder;
	public int numberCount;
	private double starDeposity;
	private double cash;
	
	
	public Conta() {
		
	}
	
	public Conta(String nameHolder, int numberCount) {
		
		this.nameHolder = nameHolder;
		this.numberCount = numberCount;
	}



	public Conta(String nameHolder, int numberCount, double starDeposity, double saldo) {
		
		this.nameHolder = nameHolder;
		this.numberCount = numberCount;
		this.starDeposity = starDeposity;
		this.cash = saldo;
	}

	public String getNameHolder() {
		return nameHolder.toUpperCase();
	}

	public void setNameHolder(String nameHolder) {
		this.nameHolder = nameHolder;
	}

	public int getNumberCount() {
		return numberCount;
	}

	public double getStarDeposity() {
		return starDeposity;
	}

	public double getSaldo() {
		return cash;
	}
	
	public double Deposity(double valor) {
		return cash = cash + valor; 
	}
	
	public double Saque(double valor) {
		return cash = cash - valor - 5; 
	}

	public String toString() {
		return "CONTA: " 
				+ getNumberCount()
				+", "
				+ "CORRENTISTA: "
				+ getNameHolder()
				+", "
				+ "SALDO: "
				+"R$"
				+ getSaldo();
	}
	
	
	
	
}
