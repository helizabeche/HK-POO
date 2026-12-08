package jogo;

import modelo.Guerreiro;
import modelo.Mestre;
import modelo.Reino;
import modelo.Reinos;
import modelo.Reliquia;
import modelo.ResultadoExpedicao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Expedicao {

    private static final int GASTO_VITORIA = 2;
    private static final int GASTO_EMPATE = 3;
    private static final int GASTO_DERROTA = 5;
    private static final int RELIQUIAS_PARA_VITORIA = 2;

    private final Guerreiro guerreiro;
    private final List<Reliquia> reliquiasConquistadas;
    private int pontuacaoTotal;
    private ResultadoExpedicao resultado;

    public Expedicao(Guerreiro guerreiro) {
        this.guerreiro = guerreiro;
        this.reliquiasConquistadas = new ArrayList<>();
        this.pontuacaoTotal = 0;
    }

    public void executar() {
        guerreiro.reiniciar();
        reliquiasConquistadas.clear();
        pontuacaoTotal = 0;

        List<Reino> reinos = Reinos.criarTodos();
        Collections.shuffle(reinos);

        System.out.println("==================================================");
        System.out.println("EXPEDIÇÃO DE " + guerreiro.getNome().toUpperCase());
        System.out.println(guerreiro.getDescricao());
        System.out.println("==================================================");

        for (Reino reino : reinos) {
            reino.visitar();
            Mestre mestre = reino.getMestre();

            System.out.println("\n-> Entrando no " + reino.getNome() + " (Elemento: " + reino.getElemento() + ")");

            int ataqueGuerreiro = guerreiro.atacar();
            int ataqueMestre = mestre.atacar();

            System.out.println("   " + guerreiro.getNome() + " atacou com " + ataqueGuerreiro
                    + " vs " + mestre.getNome() + " atacou com " + ataqueMestre);

            int gasto = calcularGastoEnergia(ataqueGuerreiro, ataqueMestre);

            // Regra da magia automática antes da morte
            if (guerreiro.getEnergia() - gasto <= 0 && ataqueGuerreiro <= ataqueMestre && guerreiro.temMagiaDisponivel()) {
                int bonus = guerreiro.usarMagia(reino);
                ataqueGuerreiro += bonus;
                gasto = calcularGastoEnergia(ataqueGuerreiro, ataqueMestre);

                System.out.println("   Novo ataque após magia: " + ataqueGuerreiro + " vs " + ataqueMestre);
            }

            guerreiro.perderEnergia(gasto);

            if (!guerreiro.estaVivo()) {
                System.out.println("   " + guerreiro.getNome() + " perdeu " + gasto
                        + " de energia e caiu em combate! (Energia: 0)");
                break;
            }

            if (ataqueGuerreiro > ataqueMestre) {
                Reliquia reliquia = reino.getReliquia();
                reliquiasConquistadas.add(reliquia);
                pontuacaoTotal += reliquia.getValor();

                System.out.println("   Vitória no confronto! (-" + gasto + " energia | Restante: "
                        + guerreiro.getEnergia() + ")");
                System.out.println("   Relíquia conquistada: " + reliquia);
            } else if (ataqueGuerreiro == ataqueMestre) {
                System.out.println("   Empate! O mestre venceu o duelo. (-" + gasto + " energia | Restante: "
                        + guerreiro.getEnergia() + ")");
            } else {
                System.out.println("   Derrota no confronto! (-" + gasto + " energia | Restante: "
                        + guerreiro.getEnergia() + ")");
            }
        }

        definirResultadoFinal();
    }

    private int calcularGastoEnergia(int ataqueGuerreiro, int ataqueMestre) {
        if (ataqueGuerreiro > ataqueMestre) {
            return GASTO_VITORIA;
        } else if (ataqueGuerreiro == ataqueMestre) {
            return GASTO_EMPATE;
        } else {
            return GASTO_DERROTA;
        }
    }

    private void definirResultadoFinal() {
        if (!guerreiro.estaVivo()) {
            resultado = ResultadoExpedicao.DERROTA_MORTE;
        } else if (reliquiasConquistadas.size() >= RELIQUIAS_PARA_VITORIA) {
            resultado = ResultadoExpedicao.VITORIA;
        } else {
            resultado = ResultadoExpedicao.DERROTA_RELIQUIAS_INSUFICIENTES;
        }
    }

    public Guerreiro getGuerreiro() {
        return guerreiro;
    }

    public List<Reliquia> getReliquiasConquistadas() {
        return reliquiasConquistadas;
    }

    public int getPontuacaoTotal() {
        return pontuacaoTotal;
    }

    public ResultadoExpedicao getResultado() {
        return resultado;
    }
}

