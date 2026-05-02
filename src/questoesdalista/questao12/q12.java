package questoesdalista.questao12;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

public class q12 {
    public static void main(String[] args) {

        List<Integer> Positivos =
                Arrays.asList(12, 32, 16, 4, 64, 62, 74, 86);

        boolean numerospositivos = Positivos.stream().allMatch(Positivo -> Positivo > 0);

        if(numerospositivos){
            System.out.println("Os números da lista são positivos: " + numerospositivos);
        }else{
            System.out.println("Nem todos os números da lista são positivos");
        }
    }
}
