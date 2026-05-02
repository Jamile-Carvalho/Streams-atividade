package questoesdalista.questao10;

import questoesdalista.questao9.Pessoa;

import java.util.*;
import java.util.stream.Collectors;

public class q10 {
    public static void main(String[] args) {

        List<Pessoa> pessoas = new ArrayList<>();

        pessoas.add(new Pessoa("João", 65));
        pessoas.add(new Pessoa("Jamil", 23));
        pessoas.add(new Pessoa("Fernando", 32));
        pessoas.add(new Pessoa("Kaleu", 19));

        Map<Integer, List<Pessoa>> agruparPessoas = pessoas.stream()
                .collect(Collectors.groupingBy(Pessoa::getIdade));

        System.out.println("Agrupando Pessoas: " + agruparPessoas);
    }
}
