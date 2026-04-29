public class Tomate extends SanduicheDecorator {

    public Tomate(Sanduiche sanduiche) {
        super(sanduiche);
    }

    public String getDescricao() {
        return sanduiche.getDescricao() + ", tomate";
    }

    public double getPreco() {
        return sanduiche.getPreco() + 1.5;
    }
} {
    
}
