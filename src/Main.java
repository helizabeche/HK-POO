
import modelo.*;

import java.util.List;
// Bolsonarista ignore isso ao iniciar seu trabalho
// Main so pra testar as classes do modelo
public class Main {

    static int acertos = 0;
    static int erros = 0;

    static void verificar(String teste, boolean ok) {
        if (ok) {
            acertos++;
            System.out.println("[OK]   " + teste);
        } else {
            erros++;
            System.out.println("[ERRO] " + teste);
        }
    }

    public static void main(String[] args) {
        Guerreiro[] guerreiros = { new AxBattler(), new TyrisFlare(), new GiliusThunderhead() };
        List<Reino> reinos = Reinos.criarTodos();
        Reino terra = reinos.get(0);
        Reino fogo = reinos.get(1);
        Reino trovao = reinos.get(2);

        System.out.println("=== Reinos ===");
        verificar("existem 3 reinos", reinos.size() == 3);
        verificar("reino da Terra tem relíquia de 10 pontos", terra.getReliquia().getValor() == 10);
        verificar("reino do Fogo tem relíquia de 20 pontos", fogo.getReliquia().getValor() == 20);
        verificar("reino do Trovão tem relíquia de 30 pontos", trovao.getReliquia().getValor() == 30);
        verificar("reino começa não visitado", !terra.isVisitado());
        terra.visitar();
        verificar("reino fica visitado depois de visitar()", terra.isVisitado());
        boolean lancou = false;
        try {
            terra.visitar();
        } catch (IllegalStateException e) {
            lancou = true;
        }
        verificar("visitar o mesmo reino duas vezes dá erro", lancou);

        System.out.println();
        System.out.println("=== Dado ===");
        boolean dentroDoLimite = true;
        for (int i = 0; i < 1000; i++) {
            int forca = guerreiros[0].atacar();
            int forcaMestre = fogo.getMestre().atacar();
            if (forca < Dado.MINIMO || forca > Dado.MAXIMO
                    || forcaMestre < Dado.MINIMO || forcaMestre > Dado.MAXIMO) {
                dentroDoLimite = false;
            }
        }
        verificar("1000 ataques ficaram entre " + Dado.MINIMO + " e " + Dado.MAXIMO, dentroDoLimite);

        System.out.println();
        System.out.println("=== Guerreiros ===");
        Guerreiro ax = guerreiros[0];
        Guerreiro tyris = guerreiros[1];
        Guerreiro gilius = guerreiros[2];

        for (Guerreiro g : guerreiros) {
            System.out.println(g.getNome() + ": " + g.getDescricao());
            verificar(g.getNome() + " começa com 9 de energia", g.getEnergia() == 9);
            verificar(g.getNome() + " começa com magia disponível", g.temMagiaDisponivel());
            verificar(g.getNome() + " começa vivo", g.estaVivo());
        }

        verificar("Ax-Battler é do elemento Terra", ax.getElemento() == Elemento.TERRA);
        verificar("Tyris-Flare é do elemento Fogo", tyris.getElemento() == Elemento.FOGO);
        verificar("Gilius-Thunderhead é do elemento Trovão", gilius.getElemento() == Elemento.TROVAO);

        System.out.println();
        System.out.println("=== Bônus da magia ===");
        verificar("Ax no reino da Terra = +2", ax.calcularBonus(terra) == 2);
        verificar("Ax no reino do Fogo = +1", ax.calcularBonus(fogo) == 1);
        verificar("Tyris no reino do Fogo = +2", tyris.calcularBonus(fogo) == 2);
        verificar("Tyris no reino do Trovão = +1", tyris.calcularBonus(trovao) == 1);
        verificar("Gilius no reino do Trovão = +2", gilius.calcularBonus(trovao) == 2);
        verificar("Gilius no reino da Terra = +1", gilius.calcularBonus(terra) == 1);

        System.out.println();
        System.out.println("=== Uso da magia (veja a saída de cada guerreiro) ===");
        int b1 = ax.usarMagia(terra);
        int b2 = tyris.usarMagia(terra);
        int b3 = gilius.usarMagia(trovao);
        verificar("Ax usou a magia no reino da Terra e ganhou +2", b1 == 2);
        verificar("Tyris usou a magia no reino da Terra e ganhou +1", b2 == 1);
        verificar("Gilius usou a magia no reino do Trovão e ganhou +2", b3 == 2);
        verificar("magia fica indisponível depois de usar", !ax.temMagiaDisponivel());
        verificar("segunda tentativa de usar a magia devolve 0", ax.usarMagia(terra) == 0);

        System.out.println();
        System.out.println("=== Energia ===");
        ax.perderEnergia(2);
        verificar("9 - 2 = 7", ax.getEnergia() == 7);
        ax.perderEnergia(3);
        verificar("7 - 3 = 4", ax.getEnergia() == 4);
        verificar("com 4 de energia ainda está vivo", ax.estaVivo());
        ax.perderEnergia(5);
        verificar("energia nunca fica abaixo de zero", ax.getEnergia() == 0);
        verificar("com 0 de energia está morto", !ax.estaVivo());

        System.out.println();
        System.out.println("=== Reiniciar ===");
        ax.reiniciar();
        verificar("reiniciar devolve 9 de energia", ax.getEnergia() == 9);
        verificar("reiniciar devolve a magia", ax.temMagiaDisponivel());

        System.out.println();
        System.out.println("=== Resultados da expedição ===");
        for (ResultadoExpedicao r : ResultadoExpedicao.values()) {
            System.out.println(r.name() + " -> " + r.getDescricao());
        }

        System.out.println();
        System.out.println("Total: " + acertos + " testes ok, " + erros + " com erro");
    }
}