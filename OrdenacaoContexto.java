import java.util.List;

public class OrdenacaoContexto {

    private Ordenador estrategia;

    // Estratégia default definida no construtor
    public OrdenacaoContexto() {
        this.estrategia = new BubbleSort(); // padrão
    }

    public void setEstrategia(Ordenador estrategia) {
        this.estrategia = estrategia;
    }

    public List<Integer> ordenar(List<Integer> elementos) {
        return estrategia.ordena(elementos);
    }
}
