
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ListaDeAtendidos {
    private List<Paciente> atendidos = new ArrayList<>();

    public void adicionarAtendido(Paciente p) {
        atendidos.add(p);
    }

    public int totalAtendidos() {
        return atendidos.size();
    }

    public double mediaIdade() {
        if (atendidos.isEmpty()) return 0.0;
        int soma = 0;
        for (Paciente p : atendidos) soma += p.idade;
        return (double) soma / atendidos.size();
    }

    public Paciente pacienteMaisIdoso() {
        if (atendidos.isEmpty()) return null;
        Paciente maisVelho = atendidos.get(0);
        for (Paciente p : atendidos) if (p.idade > maisVelho.idade) maisVelho = p;
        return maisVelho;
    }

    public void exibirRelatorio() {
        System.out.println("===== Relatório Diário =====");
        System.out.println("Total de pacientes atendidos: " + totalAtendidos());
        System.out.println("Média de idade: " + mediaIdade());
        Paciente idoso = pacienteMaisIdoso();
        if (idoso != null) System.out.println("Paciente mais idoso: " + idoso);
        System.out.println("============================");
    }

    public void exportarRelatorio(String caminhoArquivo) {
        try (FileWriter writer = new FileWriter(caminhoArquivo)) {
            writer.write("===== Relatório Diário =====\\n");
            writer.write("Total de pacientes atendidos: " + totalAtendidos() + "\\n");
            writer.write("Média de idade: " + mediaIdade() + "\\n");
            Paciente idoso = pacienteMaisIdoso();
            if (idoso != null) writer.write("Paciente mais idoso: " + idoso + "\\n");
            writer.write("============================\\n");
            System.out.println("Relatório exportado para: " + caminhoArquivo);
        } catch (IOException e) {
            System.out.println("Erro ao exportar relatório: " + e.getMessage());
        }
    }
}
