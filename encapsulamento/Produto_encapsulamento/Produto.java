package Produto_encapsulamento;

public class Produto {
	
	private static String name;
	private static double price;
	private static  int quantity;
	
	
	public static String getName() {
		return name;
	} // serve para se acessar o valor que esta no atributo na main
	public static void setName(String nome) {
		name = nome;
	} // serve para modificar o valor do atributo na classe 
	public static double getPrice() {
		return price;
	}
	public static void setPrice(double preço) {
		price = preço;
	}
	public static int getQuantity() {
		return quantity;
	}

	public static void addEstoque(int quantidade) {
		quantity += quantidade;
	}
	
	public static void removeEstoque(int quantidade) {
		quantity -= quantidade;
	}
	
	
	public String toString() {
		return "Produto nome: "
				+ getName()
				+ ", "
				+ "Preço: "
				+ getPrice()
				+ ", "
				+ "Quantidade em estoque: "
				+ getQuantity();
		
	}
	
	
	
}
