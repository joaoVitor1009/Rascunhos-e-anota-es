package condicional;

import java.util.Scanner;

public class if_e_else {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int hora = 23;

		if (hora <= 12) {
			System.out.printf("Agora são %d horas, bom dia", hora);
		} else {
			if ( hora <= 18) {
				System.out.printf("Agora são %d horas, boa tarde", hora);
			} else {
				System.out.println("Boa noite");
			}
		}
		
		//utilizando else if 
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("quantas horas");
		int horas = sc.nextInt();
		
		if (horas <= 12) {
			System.out.println("Bom dia");
		} else if (horas <= 18) {
			System.out.println("boa tarde");
		} else {System.out.println("boa noite");}

	}

}
