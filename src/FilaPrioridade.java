public class FilaPrioridade {
    private NoPrioridade frente, tras;

    public FilaPrioridade() {
        frente = null;
        tras = null;
    }

    public boolean estaVazia() {
        return frente == null;
    }

    public void enfileirar(Paciente p) {
        NoPrioridade novo = new NoPrioridade(p);
        if (estaVazia()) {
            frente = novo;
            tras = novo;
            return;
        }

        if (p.urgente) {
            novo.prox = frente;
            frente = novo;
            return;
        }

        if (p.idade > 60) {
            if (!frente.paciente.urgente && frente.paciente.idade <= 60) {
                novo.prox = frente;
                frente = novo;
                return;
            }
            NoPrioridade atual = frente;
            while (atual.prox != null &&
                    (atual.prox.paciente.urgente || atual.prox.paciente.idade > 60)) {
                atual = atual.prox;
            }
            novo.prox = atual.prox;
            atual.prox = novo;
            if (novo.prox == null) tras = novo;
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
        System.out.print("Fila de Prioridade: ");
        NoPrioridade atual = frente;
        while (atual != null) {
            System.out.print(atual.paciente + " -> ");
            atual = atual.prox;
        }
        System.out.println("null");
    }
}
