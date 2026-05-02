package questoesdalista.questao5;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class q5 {
    public static void main(String[] args) {

        List<String> names =
                Arrays.asList("Pedro", "Ana", "José", "Maria", "Antonia", "Augusto", "Carlos", "Francisco");


        List<String> novaListaNames = names.stream()
                .filter(nome -> nome.startsWith("A"))
                .sorted().toList();
        System.out.println(novaListaNames);

    }
}

