public class SistemaInvestimento {
    public static void main(String[] args) {
     
        AnaliseInvestimento analise = new AnaliseInvestimento(new RiscoConservador());
        analise.processarAnalise();

        System.out.println("Cliente alterou o perfil");

        analise.setEstrategia(new RiscoAgressive());
        analise.processarAnalise();

        System.out.println("Ajuste manual do consultor");

    
        analise.setEstrategia(new RiscoModerado());
        analise.processarAnalise();
    }
}