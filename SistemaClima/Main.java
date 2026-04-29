public class Main {
    public static void main(String[] args){

        EstacaoClimatica clima = new EstacaoClimatica();

        DisplayTemperatura d1 = new DisplayTemperatura();

        clima.adicionarDisplay(d1);

        clima.setTemperatura(30); 
    }
}