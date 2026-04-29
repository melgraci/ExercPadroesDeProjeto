import java.util.ArrayList;

public class EstacaoClimatica {

    private ArrayList<Display> displays = new ArrayList<>();

    private double temperatura;
    private double umidade;
    private String pressao;

    public void adicionarDisplay(Display d){
        displays.add(d);
    }

    public void notificar(){
        for(Display d : displays){
            d.atualizar(temperatura, umidade, pressao);
        }
    }

    public void setTemperatura(double temperatura){
        this.temperatura = temperatura;
        notificar(); 
    }
}