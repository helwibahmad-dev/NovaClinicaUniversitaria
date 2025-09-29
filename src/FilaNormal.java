public class FilaNormal {
    private Paciente[] fila;
    private int frente, tras, tamanho, capacidade;

    public FilaNormal(int capacidade) {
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
        fila[++tras] = p;
        tamanho++;
    }

    public Paciente desenfileirar() {
        if (estaVazia()) {
            System.out.println("Fila vazia!");
            return null;
        }
        Paciente p = fila[frente];
        for (int i = 0; i < tamanho - 1; i++) {
            fila[i] = fila[i + 1];
        }
        tras--;
        tamanho--;
        return p;
    }

    public void mostrar() {
        System.out.print("Fila Normal: ");
        for (int i = 0; i < tamanho; i++) {
            System.out.print(fila[i] + " ");
        }
        System.out.println();
    }
}

