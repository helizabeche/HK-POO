package modelo;

import java.util.ArrayList;
import java.util.List;

public class Reinos {

    private Reinos() {
    }

    // cria os 3 reinos (uma lista nova a cada chamada)
    public static List<Reino> criarTodos() {
        List<Reino> reinos = new ArrayList<>();

        reinos.add(new Reino("Reino da Terra", Elemento.TERRA,
                new Mestre("Mestre da Terra"),
                new Reliquia("Coração de Pedra",
                        "Uma pedra escura esculpida em forma de coração, guardada no interior da fortaleza do Reino da Terra.",
                        10)));

        reinos.add(new Reino("Reino do Fogo", Elemento.FOGO,
                new Mestre("Mestra do Fogo"),
                new Reliquia("Rubi da Chama",
                        "Uma gema vermelha cujo brilho lembra uma brasa, protegida pela Mestra do Fogo.",
                        20)));

        reinos.add(new Reino("Reino do Trovão", Elemento.TROVAO,
                new Mestre("Mestre do Trovão"),
                new Reliquia("Cristal da Tempestade",
                        "Um cristal translúcido atravessado por veios que lembram relâmpagos, guardado no Reino do Trovão.",
                        30)));

        return reinos;
    }
}
