package questoesdalista.questao11;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import static java.util.Arrays.asList;

public class q11 {
    public static void main(String[] args) {

        List<Integer> listNumbers =
                Arrays.asList(465,12,123,23,12,3,21,3,25);

        listNumbers.stream().distinct()
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);
    }
}
