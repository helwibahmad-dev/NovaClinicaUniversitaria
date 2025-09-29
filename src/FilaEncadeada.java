public class FilaEncadeada {
    private No frente, tras;

    public FilaEncadeada() {
        frente = null;
        tras = null;
    }

    public boolean estaVazia() {
        return frente == null;
    }

    public void enfileirar(Paciente p) {
        No novo = new No(p);
        if (estaVazia()) {
            frente = novo;
            tras = novo;
            return;
        }
        tras.prox = novo;
        tras = novo;
    }

    public Paciente desenfileirar() {
        if (estaVazia()) {
            System.out.println("Fila vazia!");
            return null;
        }
        Paciente p = frente.paciente;
        frente = frente.prox;
        if (frente == null) tras = null;
        return p;
    }

    public void mostrar() {
        System.out.print("Fila Encadeada: ");
        No atual = frente;
        while (atual != null) {
            System.out.print(atual.paciente + " ");
            atual = atual.prox;
        }
        System.out.println();
    }
}

