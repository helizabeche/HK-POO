package modelo;

public class TyrisFlare extends Guerreiro {

    public TyrisFlare() {
        super("Tyris-Flare", Elemento.FOGO,
                "Guerreira amazona que usa magia de fogo. Suas chamas têm maior efeito no Reino do Fogo.");
    }

    @Override
    protected void mostrarMagia(Reino reino, int bonus) {
        System.out.println("  >> " + getNome() + " usa a magia de fogo! Chamas cobrem sua espada (+"
                + bonus + " de força no " + reino.getNome() + ")");
    }
}
