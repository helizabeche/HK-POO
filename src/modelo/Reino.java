package modelo;

public class Reino {
    private final String nome;
    private final Elemento elemento;
    private final Mestre mestre;
    private final Reliquia reliquia;
    private boolean visitado;

    public Reino(String nome, Elemento elemento, Mestre mestre, Reliquia reliquia) {
        this.nome = nome;
        this.elemento = elemento;
        this.mestre = mestre;
        this.reliquia = reliquia;
        this.visitado = false;
    }

    public String getNome() {
        return nome;
    }

    public Elemento getElemento() {
        return elemento;
    }

    public Mestre getMestre() {
        return mestre;
    }

    public Reliquia getReliquia() {
        return reliquia;
    }

    public boolean isVisitado() {
        return visitado;
    }

    // deixa o reino como não visitado (para uma nova expedição)
    public void reiniciar() {
        visitado = false;
    }

    public void visitar() {
        if (visitado) {
            throw new IllegalStateException(nome + " já foi visitado");
        }
        visitado = true;
    }

    @Override
    public String toString() {
        return nome;
    }
}
