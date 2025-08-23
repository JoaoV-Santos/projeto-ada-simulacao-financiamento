package sistema.financiamento;

public class FinanciamentoVeiculo extends Financiamento {
    
    public FinanciamentoVeiculo(Cliente cliente, double valorBem) {
        super(cliente, valorBem);
    }
    
    @Override
    public boolean verificarAprovacao() {
        if (cliente.getIdade() < 18) {
            return false;
        }
        
        return true;
    }
    
    public boolean verificarAprovacaoComParcelas(int parcelas) {
        if (!verificarAprovacao()) {
            return false;
        }
        
        double parcela = calcularParcela(parcelas);
        if (parcela > cliente.getRendaMensal() * 0.20) {
            return false;
        }
        
        return true;
    }
    
    @Override
    public double calcularEntrada() {
        return valorBem * 0.10;
    }
    
    @Override
    public double calcularParcela(int parcelas) {
        double valorFinanciado = valorBem - calcularEntrada();
        double taxaMensal = 0.015;
        
        return valorFinanciado * (taxaMensal * Math.pow(1 + taxaMensal, parcelas)) / 
               (Math.pow(1 + taxaMensal, parcelas) - 1);
    }
    
    @Override
    public int getParcelasMaximas() {
        return 60;
    }
    
    @Override
    public String getMotivoReprovacao() {
        if (cliente.getIdade() < 18) {
            return "Idade minima para financiamento de veiculo eh 18 anos.";
        }
        
        return "";
    }
    
    public String getMotivoReprovacaoComParcelas(int parcelas) {
        if (cliente.getIdade() < 18) {
            return "Idade minima para financiamento de veiculo eh 18 anos.";
        }
        
        double parcela = calcularParcela(parcelas);
        if (parcela > cliente.getRendaMensal() * 0.20) {
            return "Parcela ultrapassa 20% da renda mensal.";
        }
        
        return "";
    }
}
