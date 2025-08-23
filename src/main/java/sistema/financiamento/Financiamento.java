package sistema.financiamento;

public abstract class Financiamento {
    protected Cliente cliente;
    protected double valorBem;
    
    public Financiamento(Cliente cliente, double valorBem) {
        this.cliente = cliente;
        this.valorBem = valorBem;
    }
    
    public abstract boolean verificarAprovacao();
    public abstract double calcularEntrada();
    public abstract double calcularParcela();
    public abstract int calcularParcelas();
    public abstract String getMotivoReprovacao();
    
    public Cliente getCliente() {
        return cliente;
    }
    
    public double getValorBem() {
        return valorBem;
    }
}
