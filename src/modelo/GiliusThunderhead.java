package modelo;

public class GiliusThunderhead extends Guerreiro {

    public GiliusThunderhead() {
        super("Gilius-Thunderhead", Elemento.TROVAO,
                "Guerreiro anão que usa magia de relâmpago. Seu poder tem maior efeito no Reino do Trovão.");
    }

    @Override
    protected void mostrarMagia(Reino reino, int bonus) {
        System.out.println("  >> " + getNome() + " usa a magia de relâmpago! Raios caem do céu (+"
                + bonus + " de força no " + reino.getNome() + ")");
    }
}
