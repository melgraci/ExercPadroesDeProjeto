public class Main {
    public static void main(String[] args) {
        AreaCalculavel area = new RetanguloAdapter(5, 10);
        System.out.println("Área: " + area.calcularArea());
    }
}
