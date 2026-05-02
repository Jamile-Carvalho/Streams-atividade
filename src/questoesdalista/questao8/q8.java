package questoesdalista.questao8;

import java.util.Arrays;
import java.util.List;

public class q8 {
    public static void main(String[] args) {

        List<String> palavras = Arrays
                .asList("Raul","Otávio","Kênia","Fernando", "Natanael", "Miguel");
        long totalDeLetras = palavras.stream().filter(p-> p.length() > 5).count();

        System.out.println("O total de palavras com mais de 5 letras é: " + totalDeLetras);
    }
}
