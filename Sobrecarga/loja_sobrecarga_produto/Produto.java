package loja_sobrecarga_produto;
/*
 Explicações basicas de codigos, metodos na classe e construtor
 */
public class Produto {
// ATRIBUTOS
	
	public String nome;
	public double preço;
	public int quantidade;
	
//METODOS E CONSTRUTORES
	
	public Produto() {
	} /* isso é um construtor padrão, onde ele inicializa todos os atributos da classe com valores 0
	 ele mantem os atributos solidos, ja que por sua vez quando se inicializa um construtor personalizado,
	 ou seja, aqueles que recebem parametros, o construtor padrão do java para de ser utilizado,
	 isso é de importancia para se manter os atributos solidos e constantes ate o final. ele se
	 enquadra como sobrecarga */
	
	public Produto(String nome, double preço) {
		this.nome = nome;
		this.preço = preço;
	} // esse construtor faz com que o produto inserido na main inicialize com 0 em estoque, proposta de melhoria
	// ja que ao cadastrar um produto não necessariamente precise ter ele em estoque.
	
	public Produto (String none, double preço, int quantidade) {
		this.nome = nome;
		this.preço = preço;
		this.quantidade = quantidade;
	} // construtor é uma melhoria no codigo, preze por fazer sempre. 
	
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
