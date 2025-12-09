import java.util.List;

public class BubbleSort implements Ordenador {

    @Override
    public List<Integer> ordena(List<Integer> elementos) {
        System.out.println("Ordenando usando Bubble Sort...");
        // simulação: não precisa implementar de verdade
        elementos.sort(Integer::compareTo);
        return elementos;
    }
}
