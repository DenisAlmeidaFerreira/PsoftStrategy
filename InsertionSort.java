import java.util.List;

public class InsertionSort implements Ordenador {

    @Override
    public List<Integer> ordena(List<Integer> elementos) {
        System.out.println("Ordenando usando Insertion Sort...");
        elementos.sort(Integer::compareTo);
        return elementos;
    }
}
