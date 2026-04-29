public class Main {
    public static void main(String[] args) {


     Sanduiche s = new SanduicheSimples();
        s = new Queijo(s);
        s = new Bacon(s);

        System.out.println(s.getDescricao());
        System.out.println("Preço: " + s.getPreco());
    }
}
