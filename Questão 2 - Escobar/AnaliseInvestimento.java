public class AnaliseInvestimento {
    
    private iCalculoRisco estrategia;

    public AnaliseInvestimento(iCalculoRisco estrategiaInicial) {
        this.estrategia = estrategiaInicial;
    }

    public void setEstrategia(iCalculoRisco novaEstrategia) {
        this.estrategia = novaEstrategia;
    }
    public void processarAnalise() {
        this.estrategia.calcular();
    }
}