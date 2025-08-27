package sistema.financiamento;

public abstract class Financiamento {
    protected Cliente cliente;
    protected double valorBem;
    protected int parcelasEscolhidas;
    protected String motivoReprovacao;
    
    public Financiamento(Cliente cliente, double valorBem) {
        this.cliente = cliente;
        this.valorBem = valorBem;
        this.parcelasEscolhidas = 0;
    }
    
    public abstract boolean verificarAprovacao();
    public abstract double calcularEntrada();
    public abstract double calcularParcela(int parcelas);
    public abstract int getParcelasMaximas();
    public abstract void setMotivoReprovacao(String motivo);
    
    public void setParcelasEscolhidas(int parcelas) {
        this.parcelasEscolhidas = parcelas;
    }
    
    public int getParcelasEscolhidas() {
        return parcelasEscolhidas;
    }
    
    public Cliente getCliente() {
        return cliente;
    }
    
    public double getValorBem() {
        return valorBem;
    }
}
