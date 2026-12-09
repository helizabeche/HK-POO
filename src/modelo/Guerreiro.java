package modelo;

public abstract class Guerreiro {
    public static final int ENERGIA_INICIAL = 9;
    public static final int BONUS_AFINIDADE = 2;
    public static final int BONUS_NORMAL = 1;

    private final String nome;
    private final Elemento elemento;
    private final String descricao;
    private int energia;
    private boolean magiaDisponivel;

    protected Guerreiro(String nome, Elemento elemento, String descricao) {
        this.nome = nome;
        this.elemento = elemento;
        this.descricao = descricao;
        reiniciar();
    }

    // volta ao estado do início da partida
    public final void reiniciar() {
        energia = ENERGIA_INICIAL;
        magiaDisponivel = true;
    }

    public int atacar() {
        return Dado.rolar();
    }

    // bônus é 2 no reino do próprio elemento e 1 nos outros
    public int calcularBonus(Reino reino) {
        if (reino.getElemento() == elemento) {
            return BONUS_AFINIDADE;
        }
        return BONUS_NORMAL;
    }

    // gasta a magia e devolve o bônus (0 se a magia já foi usada)
    public int usarMagia(Reino reino) {
        if (reino == null) {
            throw new IllegalArgumentException("Reino não pode ser nulo");
        }
        if (!magiaDisponivel) {
            return 0;
        }
        int bonus = calcularBonus(reino);
        magiaDisponivel = false;
        mostrarMagia(reino, bonus);
        return bonus;
    }

    // cada guerreiro mostra a sua magia no console
    protected abstract void mostrarMagia(Reino reino, int bonus);

    public void perderEnergia(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade não pode ser negativa");
        }
        energia = energia - quantidade;
        if (energia < 0) {
            energia = 0;
        }
    }

    public boolean estaVivo() {
        return energia > 0;
    }

    public boolean temMagiaDisponivel() {
        return magiaDisponivel;
    }

    public String getNome() {
        return nome;
    }

    public Elemento getElemento() {
        return elemento;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getEnergia() {
        return energia;
    }

    @Override
    public String toString() {
        return nome + " (" + elemento + ") - energia: " + energia
                + " - magia: " + (magiaDisponivel ? "disponível" : "usada");
    }
}
