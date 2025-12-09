import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        OrdenacaoContexto contexto = new OrdenacaoContexto();

        var lista = Arrays.asList(5, 1, 4, 2, 8);

        System.out.println("Usando estratégia padrão:");
        contexto.ordenar(lista);

        System.out.println("\nTrocando para QuickSort:");
        contexto.setEstrategia(new QuickSort());
        contexto.ordenar(lista);

        System.out.println("\nTrocando para MergeSort:");
        contexto.setEstrategia(new MergeSort());
        contexto.ordenar(lista);
    }
}
