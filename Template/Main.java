public class Main {
      public static void main(String[] args) {

        
        RelatorioTemplate pdf = new RelatorioPDF();
        pdf.gerar();

        RelatorioTemplate csv = new RelatorioCSV();
        csv.gerar();
    }
}
