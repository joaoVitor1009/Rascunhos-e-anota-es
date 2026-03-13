package condicional;

public class condicao_ternaria {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double preco, desconto;
		
		preco = 30;
		
		// condicao ternaria é um if else, porem se escreve desta forma, uma condição em () 
		// logo apos um sinal de ? e ai sim vem a primeira operação caso o que for dentro do ()
		// for verdadeiro, dois ponto logo apos : para escrever caso a informação for falsa.
		// so aceita uma verdadeira e uma falsa e é apenas para valores numeros.
		desconto = (preco<20) ? preco * 0.02 : preco * 0.2;
		
		System.out.println(desconto);

		//DICA PARA DEBUBG - BOTÃO DIREITO DO MOUSE APERTAR TOGGLLE E DPS DEBUG
	}

}
