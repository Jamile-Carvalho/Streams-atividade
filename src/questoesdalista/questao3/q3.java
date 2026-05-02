package questoesdalista.questao3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class q3 {
    public static void main(String[] args) {

        List<Integer> numeros = Arrays.asList(2,3,4,56,6);


        numeros.forEach(n -> System.out.println(n*2));
    }
}
