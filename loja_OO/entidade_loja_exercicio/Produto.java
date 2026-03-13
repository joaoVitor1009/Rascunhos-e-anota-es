package entidade_loja_exercicio;
/*
 Explicações basicas de codigos e de metodos na classe
 */
public class Produto {
// ATRIBUTOS
	
	public String nome;
	public double preço;
	public int quantidade;
	
//METODOS
	
	public double totalValorNoEstoque() {
		return preço * quantidade;
	}
	
	public void addProduto(int quantidade) {
		this.quantidade += quantidade;
	}
	public void removerProduto(int quantidade) {
		this.quantidade -= quantidade;
	}
	public String toString() {
		return "Produto: " 
	+ nome 
	+ ", $ " 
	+ String.format("%.2f", preço) // Esse String.format() pode ser usado para definir a formatação dos numeros, dentro da classe tostring, não se usa ;
	+ ", " 
	+ quantidade 
	+ " " 
	+ "unidades, Total no estoque: $ " 
	+ String.format("%.2f", totalValorNoEstoque()); //tostring não return sysout, escreve nele como se ele ja fosse um sysout.
		
	} // serve para transformar o objeto em String, em resumo, nele você formata a forma que o
	//objeto retorna impresso a informação.
	//tostring retorna valor, não é necessario informar na main o metodo tostring, o java ja localiza na classe e chama por padrão
}
