public class NoPrioridade {
    Paciente paciente;
    NoPrioridade prox;

    public NoPrioridade(Paciente paciente) {
        this.paciente = paciente;
        this.prox = null;
    }
}
