
import dao.ExpedicaoDAO;
import jogo.Expedicao;
import modelo.AxBattler;
import modelo.GiliusThunderhead;
import modelo.Guerreiro;
import modelo.Reliquia;
import modelo.TyrisFlare;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        ExpedicaoDAO dao = new ExpedicaoDAO();
        dao.criarTabela();

        List<Guerreiro> guerreiros = List.of(
                new AxBattler(),
                new TyrisFlare(),
                new GiliusThunderhead()
        );

        for (Guerreiro guerreiro : guerreiros) {
            Expedicao expedicao = new Expedicao(guerreiro);
            expedicao.executar();

            exibirResumo(expedicao);

            dao.salvar(
                    guerreiro.getNome(),
                    expedicao.getPontuacaoTotal(),
                    expedicao.getResultado().getDescricao()
            );
        }

        exibirRanking(dao);
    }

    private static void exibirResumo(Expedicao expedicao) {
        Guerreiro guerreiro = expedicao.getGuerreiro();

        System.out.println("\n--- RESUMO DA EXPEDIÇÃO ---");
        System.out.println("Guerreiro: " + guerreiro.getNome());
        System.out.println("Energia final: " + guerreiro.getEnergia());
        System.out.println("Resultado: " + expedicao.getResultado().getDescricao());
        System.out.println("Pontuação total: " + expedicao.getPontuacaoTotal() + " pontos");
        System.out.println("Relíquias conquistadas:");

        if (expedicao.getReliquiasConquistadas().isEmpty()) {
            System.out.println("  (Nenhuma relíquia conquistada)");
        } else {
            for (Reliquia reliquia : expedicao.getReliquiasConquistadas()) {
                System.out.println("  - " + reliquia);
            }
        }
        System.out.println();
    }

    private static void exibirRanking(ExpedicaoDAO dao) {
        System.out.println("==================================================");
        System.out.println("           RANKING GERAL DE EXPEDIÇÕES            ");
        System.out.println("==================================================");

        List<String> ranking = dao.listarRanking();
        if (ranking.isEmpty()) {
            System.out.println("Nenhuma expedição registrada ainda.");
        } else {
            for (String linha : ranking) {
                System.out.println(linha);
            }
        }
    }
}