package modelo;

public class AxBattler extends Guerreiro {

    public AxBattler() {
        super("Ax-Battler", Elemento.TERRA,
                "Guerreiro bárbaro que usa magia vulcânica. Seu poder tem maior efeito no Reino da Terra.");
    }

    @Override
    protected void mostrarMagia(Reino reino, int bonus) {
        System.out.println("  >> " + getNome() + " usa a magia vulcânica! A terra treme e lava jorra (+"
                + bonus + " de força no " + reino.getNome() + ")");
    }
}
