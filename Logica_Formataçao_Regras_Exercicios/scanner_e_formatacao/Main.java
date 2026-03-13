package scanner_e_formatacao;

import java.util.Locale;

public class Main {
	

	public static void main(String[] args) {
		
		// %f = numero com decimal, %d para inteiro, %s para String//
		
		String nome = "maria";
		int idade = 31;
		double renda = 10000.00;
		
		// esses %"" substituem colocar o nome das variaveis no sout, porem precisa colocar em ordem respectiva se não vira bagunça//
		 // System.out.printf("%s tem %d de idade e ganha %.2f de salario", nome, idade, renda);
		
		//exercicio//
		
		String produto1 = "computer";
		String produto2 = "Office desk";
		
		int age = 30;
		int code = 5290;
		char gender = 'f';
		
		double preco1 = 2100.0;
		double preco2 = 650.0;
		double measure = 53.234567;
		
		Locale.setDefault(Locale.US);
		
		System.out.printf("Products %n" + produto1 + ", wich price is $ %.2f%n " + produto2 
				+ ", wich price is $ %.2f%n" , preco1, preco2);	
		}

}
