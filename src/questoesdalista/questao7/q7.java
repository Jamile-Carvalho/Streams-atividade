package questoesdalista.questao7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class q7 {
    public static void main(String[] args) {

        List<Integer> Somatorio = Arrays.asList(12, 32, 16, 4, 64, 62, 74, 86);

        int soma = Somatorio.stream().reduce(0, (total, valor) -> total + valor);

        System.out.println(soma);
    }
}
