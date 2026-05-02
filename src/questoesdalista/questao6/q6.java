package questoesdalista.questao6;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class q6 {
    public static void main(String[] args) {

        List<Integer> listaInteiro = Arrays.
                asList(1, 2, 87, 4, 65, 68, 74, 86, 98, 10);

        Optional<Integer> maior = listaInteiro.stream().max(Comparator.naturalOrder());

        if(maior.isPresent()){
            System.out.println("O maior número da lista é: " + maior.get());
        }else{
            System.out.println("Número não encontrado");
        }

    }
}
