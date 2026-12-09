package modelo;

public class Reliquia {
    private final String nome;
    private final String descricao;
    private final int valor;

    public Reliquia(String nome, String descricao, int valor) {
        this.nome = nome;
        this.descricao = descricao;
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return nome + " (" + valor + " pontos) - " + descricao;
    }
}
