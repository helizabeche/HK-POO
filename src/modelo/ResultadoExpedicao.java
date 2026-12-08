package modelo;

public enum ResultadoExpedicao {
    VITORIA("Vitória"),
    DERROTA_RELIQUIAS_INSUFICIENTES("derrota por relíquias insuficientes"),
    DERROTA_MORTE("derrota por morte do guerreiro");

    private final String descricao;

    ResultadoExpedicao(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
