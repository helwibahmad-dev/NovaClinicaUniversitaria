//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Testes de filas e lista
        FilaNormal fn = new FilaNormal(5);
        fn.enfileirar(new Paciente("João", 25, false));
        fn.enfileirar(new Paciente("Maria", 40, false));
        fn.mostrar();
        fn.desenfileirar();
        fn.mostrar();

        FilaCircular fc = new FilaCircular(5);
        fc.enfileirar(new Paciente("Ana", 30, false));
        fc.enfileirar(new Paciente("Carlos", 70, false));
        fc.mostrar();
        fc.desenfileirar();
        fc.mostrar();

        FilaEncadeada fe = new FilaEncadeada();
        fe.enfileirar(new Paciente("Michael", 35, false));
        fe.enfileirar(new Paciente("Helwi", 20, true));
        fe.mostrar();
        fe.desenfileirar();
        fe.mostrar();

        FilaPrioridade fp = new FilaPrioridade();
        fp.enfileirar(new Paciente("Nasser", 22, true));
        fp.enfileirar(new Paciente("Rozilda", 45, false));
        fp.enfileirar(new Paciente("Zé", 90, true));
        fp.enfileirar(new Paciente("Maria Antonia", 56, false));
        fp.mostrar();
        while (!fp.estaVazia()) System.out.println("Atendido: " + fp.desenfileirar());

        ListaDeAtendidos lista = new ListaDeAtendidos();
        lista.adicionarAtendido(new Paciente("Marcelo", 29, true));
        lista.adicionarAtendido(new Paciente("Joana", 35, true));
        lista.adicionarAtendido(new Paciente("Maykon", 26, false));
        lista.exibirRelatorio();
        lista.exportarRelatorio("relatorio_diario.txt");
    }
}
