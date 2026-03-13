package Listas;

import java.util.ArrayList;
import java.util.List;

public class arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> list = new ArrayList<>();
		
		list.add("Maria"); // adicionar elementos na array
		
		
		list.remove(0); // remover elementos da lista, pode se escrever o valor com "" que a list compara
		// e remove 
		
		System.out.println(list.size()); // tamanho da lista
		
		list.removeIf(x -> x.charAt(0) == 'M'); // remover por predicado, -> seria tal que
		
		list.indexOf("Maria"); // traz a posição onde esta o valor entre parenteses, retorna um numero
		
		
		for(String a : list) {
			System.out.println(a);
		} // for each para percorrer a lista, apelidar os elementos e imprimir eles
	}

}
