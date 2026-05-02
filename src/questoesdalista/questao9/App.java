package questoesdalista.questao9;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu nome:");
        String nome = scanner.nextLine();
        System.out.println("Digite sua idade:");
        int idade = scanner.nextInt();

        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(new Pessoa(nome, idade));

        List<String>maiorDeIdade = new ArrayList<>();

        for (Pessoa pessoa : pessoas) {
            if(pessoa.getIdade() > 18){
                maiorDeIdade.add(pessoa.getNome());
                System.out.println("Você é maior de idade");
            }else{
                System.out.println("Você é menor de idade ");
            }
        }
    }
}
