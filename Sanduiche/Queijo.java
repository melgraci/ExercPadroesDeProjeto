public class Queijo extends SanduicheDecorator {

    public Queijo(Sanduiche sanduiche) {
        super(sanduiche);
    }

    public String getDescricao() {
        return sanduiche.getDescricao() + ", queijo";
    }

    public double getPreco() {
        return sanduiche.getPreco() + 2.0;
    }

    
}
