package questoesdalista.questao4;

import java.util.Arrays;
import java.util.List;

public class q4 {
    public static void main(String[] args) {

        List<Integer> maiorQueDez =
                Arrays.asList(4, 25, 32, 5,45, 13,8, 77,58,2,52);

        maiorQueDez.stream().filter(n -> n > 10)
                .forEach(System.out::println);
    }
}
