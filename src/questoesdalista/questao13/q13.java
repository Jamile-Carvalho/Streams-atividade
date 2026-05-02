package questoesdalista.questao13;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class q13 {
    public static void main(String[] args) {

        List<Pedidos> pedido = new ArrayList<>(Arrays.asList(
                new Pedidos(1, 150),
                new Pedidos(2, 30),
                new Pedidos(4, 120),
                new Pedidos(3, 320)
        ));

        var result = pedido.stream()
                .map(p-> p.getValor()).reduce(0.0, Double::sum);

        System.out.println(result);
    }
}
