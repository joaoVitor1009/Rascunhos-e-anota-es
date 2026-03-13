package funcoes_string;

public class funcao_para_strings {

	public static void main(String[] args) {

		/*
		 Formatar: toLowerCase() transformar para minusculo, toUpperCase()transformar para minusculo
		 trim()tira os espaços.

		 Recortar: substring(posição) recorta da posição em diante, substring(posição, posição)recorta
		 da posição inicio abaixo da posição fim informada.

		 Substituir: Replace(char, char) substitui caracteres por outros, Replace (string, string)
		 substituir string por outra.

		 Buscar: indexOf buscar a posição de alguma parte da string, LastIndexOf

		 str.Split("") recortar a string com base em um separador colocado no parenteses
		 ele guarda em um vetor os elementos da string ue não se enquaddram no separador
		 */

		String original = "abcde ABCDE DFGH dfgh abc    ";

		String s1, s2, s3, s4, s5, s6, s7;
		s1 = original.toLowerCase();
		s2 = original.toUpperCase();
		s3 = original.trim();
		s4 = original.substring(2);
		s5 = original.substring(1, 7);
		s6 = original.replace('a', '1'); // asplas simples para unicos caracteres
		s7 = original.replace("abc", "123"); // asplas compostas para palavras ou mais de 1 caracter
		int a = original.indexOf("bc");
		int b = original.lastIndexOf("bc");

		System.out.println(s1 + "_");
		System.out.println(s2 + "_");
		System.out.println(s3 + "_");
		System.out.println(s4 + "_");
		System.out.println(s5 + "_");
		System.out.println(s6 + "_");
		System.out.println(s7 + "_");
		System.out.println(a + "_");
		System.out.println(b + "_");
		System.out.println();
		//split()

		String s, d, f, g; 
		s = "batata maça limão";

		String[] vect = s.split(" ");
		d = vect[0];
		f = vect[1];
		g = vect[2];

		System.out.println(d);
		System.out.println(f);
		System.out.println(g);

		//

	}

}
