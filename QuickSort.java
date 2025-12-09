import java.util.List;

public class QuickSort implements Ordenador {

    @Override
    public List<Integer> ordena(List<Integer> elementos) {
        System.out.println("Ordenando usando Quick Sort...");
        elementos.sort(Integer::compareTo);
        return elementos;
    }
}