import java.util.List;

public class MergeSort implements Ordenador {

    @Override
    public List<Integer> ordena(List<Integer> elementos) {
        System.out.println("Ordenando usando Merge Sort...");
        elementos.sort(Integer::compareTo);
        return elementos;
    }
}
