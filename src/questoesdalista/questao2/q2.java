package questoesdalista.questao2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class q2 {
    public static void main(String[] args) {

    List<String> nomes = new ArrayList<>();

    Scanner input = new Scanner(System.in);
        System.out.print("Digite um nome: ");
        nomes.add(input.next());
        System.out.print("Digite outro nome: ");
        nomes.add(input.next());
        System.out.print("Digite mais nome: ");
        nomes.add(input.next());
        System.out.print("Digite outro nome: ");
        nomes.add(input.next());

        List<String> nomeMaiusculas = nomes.stream()
                .map(String::toUpperCase).sorted().toList();

        for (String nome : nomeMaiusculas){
            System.out.println(nome);
        }

    }

}
