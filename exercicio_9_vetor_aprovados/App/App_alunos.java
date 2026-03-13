package App;

import java.util.Scanner;
import Alunos.Alunos;

public class App_alunos {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        
        System.out.print("Quantos alunos serão digitados: ");
        int n = sc.nextInt();
        Alunos[] alunos = new Alunos[n];

        for (int i = 0; i < n; i++) {
            System.out.printf("Digite o nome, primeira e segunda nota do %dº aluno:\n", i + 1);
            
            sc.nextLine();  // Consumir quebra de linha pendente
            String nome = sc.nextLine(); 
            double n1 = sc.nextDouble();
            double n2 = sc.nextDouble();

            alunos[i] = new Alunos(nome, n1, n2);
        }

        System.out.println("Alunos aprovados: ");
        
        for (int i = 0; i < n; i++) {
            if (alunos[i].getMedia() >= 6) {
                System.out.println(alunos[i].getNome());
            }
        }
    }
}
