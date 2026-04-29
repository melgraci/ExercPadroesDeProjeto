class Bacon extends SanduicheDecorator {

    public Bacon(Sanduiche sanduiche) {
        super(sanduiche);
    }

    public String getDescricao() {
        return sanduiche.getDescricao() + ", bacon";
    }

    public double getPreco() {
        return sanduiche.getPreco() + 3.0;
    }
}