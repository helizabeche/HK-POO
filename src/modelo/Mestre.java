package modelo;

public class Mestre {
    private final String nome;

    public Mestre(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public int atacar() {
        return Dado.rolar();
    }

    @Override
    public String toString() {
        return nome;
    }
}
