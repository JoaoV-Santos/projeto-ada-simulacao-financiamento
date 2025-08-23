package sistema.financiamento;

public class FinanciamentoImovel extends Financiamento {
    
    public FinanciamentoImovel(Cliente cliente, double valorBem) {
        super(cliente, valorBem);
    }
    
    @Override
    public boolean verificarAprovacao() {
        if (cliente.getIdade() < 21) {
            return false;
        }
        
        return true;
    }
    
    public boolean verificarAprovacaoComParcelas(int parcelas) {
        if (!verificarAprovacao()) {
            return false;
        }
        
        double parcela = calcularParcela(parcelas);
        if (parcela > cliente.getRendaMensal() * 0.30) {
            return false;
        }
        
        return true;
    }
    
    @Override
    public double calcularEntrada() {
        return valorBem * 0.20;
    }
    
    @Override
    public double calcularParcela(int parcelas) {
        double valorFinanciado = valorBem - calcularEntrada();
        double taxaMensal = 0.08 / 12;
        
        return valorFinanciado * (taxaMensal * Math.pow(1 + taxaMensal, parcelas)) / 
               (Math.pow(1 + taxaMensal, parcelas) - 1);
    }
    
    @Override
    public int getParcelasMaximas() {
        return 360;
    }
    
    @Override
    public String getMotivoReprovacao() {
        if (cliente.getIdade() < 21) {
            return "Idade minima para financiamento de imovel eh 21 anos.";
        }
        
        return "";
    }
    
    public String getMotivoReprovacaoComParcelas(int parcelas) {
        if (cliente.getIdade() < 21) {
            return "Idade minima para financiamento de imovel eh 21 anos.";
        }
        
        double parcela = calcularParcela(parcelas);
        if (parcela > cliente.getRendaMensal() * 0.30) {
            return "Parcela ultrapassa 30% da renda mensal.";
        }
        
        return "";
    }
}
