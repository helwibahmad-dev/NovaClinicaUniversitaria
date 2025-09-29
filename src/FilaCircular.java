public class FilaCircular {
    private Paciente[] fila;
    private int frente, tras, tamanho, capacidade;

    public FilaCircular(int capacidade) {
        this.capacidade = capacidade;
        fila = new Paciente[capacidade];
        frente = 0;
        tras = -1;
        tamanho = 0;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public boolean estaCheia() {
        return tamanho == capacidade;
    }

    public void enfileirar(Paciente p) {
        if (estaCheia()) {
            System.out.println("Fila cheia!");
            return;
        }
        tras = (tras + 1) % capacidade;
        fila[tras] = p;
        tamanho++;
    }

    public Paciente desenfileirar() {
        if (estaVazia()) {
            System.out.println("Fila vazia!");
            return null;
        }
        Paciente p = fila[frente];
        frente = (frente + 1) % capacidade;
        tamanho--;
        return p;
    }

    public void mostrar() {
        System.out.print("Fila Circular: ");
        for (int i = 0; i < tamanho; i++) {
            int index = (frente + i) % capacidade;
            System.out.print(fila[index] + " ");
        }
        System.out.println();
    }
}
