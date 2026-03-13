package programa_Principal;

import java.util.Scanner;

import Client.Client;

public class App {

	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		int opção = -1;
		opção = menu();
		
		while(opção != 0) {
			
			if(opção == 1) {
				System.out.println("feito");
			}
		}
		
	
		

	}

	public static int menu() {
		System.out.println("1. Cadastrar seu perfil");
		System.out.println("2. Entrar no seu perfil");
		return sc.nextInt();
	}
	
	public static void menuCliente(int opção) {
		System.out.println("1. Cadastrar ");
	}
}
