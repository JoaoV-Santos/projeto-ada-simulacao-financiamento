package sistema.financiamento;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.IOException;

public class SistemaFinanciamentoMelhorado {
    private static List<FinanciamentoImovel> imoveis = new ArrayList<>();
    private static List<FinanciamentoVeiculo> veiculos = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        int opcao;
        
        do {
            limparConsole();
            exibirMenu();
            try {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Opcao invalida! Digite um numero.");
                scanner.nextLine();
                opcao = -1;
            }
            
            switch (opcao) {
                case 1:
                    processarFinanciamentoImovel();
                    break;
                case 2:
                    processarFinanciamentoVeiculo();
                    break;
                case 3:
                    listarFinanciamentosImoveis();
                    break;
                case 4:
                    listarFinanciamentosVeiculos();
                    break;
                case 0:
                    limparConsole();
                    System.out.println("Obrigado por usar o Sistema de Financiamento!");
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
            
            if (opcao != 0) {
                System.out.println("\nPressione Enter para continuar...");
                scanner.nextLine();
            }
            
        } while (opcao != 0);
        
        scanner.close();
    }
    
    private static void limparConsole() {
        try {
            String os = System.getProperty("os.name").toLowerCase();
            
            if (os.contains("win")) {
                // Windows
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                // Linux/Mac
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (IOException | InterruptedException e) {
            // Se falhar, usa uma alternativa simples
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }
    
    private static void exibirMenu() {
        System.out.println("==========================================");
        System.out.println("       SISTEMA DE FINANCIAMENTO");
        System.out.println("==========================================");
        System.out.println(" 1 - Financiamento de Imovel");
        System.out.println(" 2 - Financiamento de Veiculo");
        System.out.println(" 3 - Listar Financiamentos Imoveis");
        System.out.println(" 4 - Listar Financiamentos Veiculos");
        System.out.println(" 0 - Sair");
        System.out.println("==========================================");
        System.out.print("Escolha uma opcao: ");
    }
    
    private static void processarFinanciamentoImovel() {
        limparConsole();
        System.out.println("==========================================");
        System.out.println("      FINANCIAMENTO DE IMOVEL");
        System.out.println("==========================================");
        
        Cliente cliente = coletarDadosCliente();
        System.out.print("Digite o valor do imovel: R$ ");
        double valorImovel = scanner.nextDouble();
        
        FinanciamentoImovel financiamento = new FinanciamentoImovel(cliente, valorImovel);
        
        System.out.printf("Digite o numero de parcelas (maximo %d): ", financiamento.getParcelasMaximas());
        int parcelas = scanner.nextInt();
        
        // Validar número de parcelas
        if (parcelas <= 0 || parcelas > financiamento.getParcelasMaximas()) {
            System.out.printf("\nX Numero de parcelas invalido! Deve ser entre 1 e %d.\n", financiamento.getParcelasMaximas());
            return;
        }
        
        // Verificar aprovação com o número de parcelas escolhido
        if (!((FinanciamentoImovel) financiamento).verificarAprovacaoComParcelas(parcelas)) {
            System.out.println("\nX FINANCIAMENTO REPROVADO!");
            System.out.println("Motivo: " + ((FinanciamentoImovel) financiamento).getMotivoReprovacaoComParcelas(parcelas));
            return;
        }
        
        imoveis.add(financiamento);
        
        exibirResultado(financiamento, parcelas);
    }
    
    private static void processarFinanciamentoVeiculo() {
        limparConsole();
        System.out.println("==========================================");
        System.out.println("      FINANCIAMENTO DE VEICULO");
        System.out.println("==========================================");
        
        Cliente cliente = coletarDadosCliente();
        System.out.print("Digite o valor do veiculo: R$ ");
        double valorVeiculo = scanner.nextDouble();
        
        FinanciamentoVeiculo financiamento = new FinanciamentoVeiculo(cliente, valorVeiculo);
        
        System.out.printf("Digite o numero de parcelas (maximo %d): ", financiamento.getParcelasMaximas());
        int parcelas = scanner.nextInt();
        
        // Validar número de parcelas
        if (parcelas <= 0 || parcelas > financiamento.getParcelasMaximas()) {
            System.out.printf("\nX Numero de parcelas invalido! Deve ser entre 1 e %d.\n", financiamento.getParcelasMaximas());
            return;
        }
        
        // Verificar aprovação com o número de parcelas escolhido
        if (!((FinanciamentoVeiculo) financiamento).verificarAprovacaoComParcelas(parcelas)) {
            System.out.println("\nX FINANCIAMENTO REPROVADO!");
            System.out.println("Motivo: " + ((FinanciamentoVeiculo) financiamento).getMotivoReprovacaoComParcelas(parcelas));
            return;
        }
        
        veiculos.add(financiamento);
        
        exibirResultado(financiamento, parcelas);
    }
    
    private static Cliente coletarDadosCliente() {
        System.out.println("\n--- DADOS DO CLIENTE ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        
        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        
        System.out.print("Renda mensal: R$ ");
        double renda = scanner.nextDouble();
        
        return new Cliente(nome, idade, renda);
    }
    
    private static void exibirResultado(Financiamento financiamento, int parcelas) {
        System.out.println("\n==========================================");
        System.out.println("    OK FINANCIAMENTO APROVADO!");
        System.out.println("==========================================");
        System.out.printf("Entrada necessaria: R$ %.2f\n", financiamento.calcularEntrada());
        System.out.printf("Valor financiado:   R$ %.2f\n", 
            financiamento.getValorBem() - financiamento.calcularEntrada());
        System.out.printf("Numero de parcelas: %d\n", parcelas);
        System.out.printf("Valor da parcela:   R$ %.2f\n", financiamento.calcularParcela(parcelas));
        System.out.printf("Valor total:        R$ %.2f\n", 
            financiamento.calcularEntrada() + (financiamento.calcularParcela(parcelas) * parcelas));
        System.out.println("==========================================");
    }
    
    private static void listarFinanciamentosImoveis() {
        limparConsole();
        System.out.println("==========================================");
        System.out.println("    FINANCIAMENTOS DE IMOVEIS");
        System.out.println("==========================================");
        
        if (imoveis.isEmpty()) {
            System.out.println("\nNenhum financiamento de imovel cadastrado.");
            return;
        }
        
        for (int i = 0; i < imoveis.size(); i++) {
            FinanciamentoImovel fi = imoveis.get(i);
            System.out.println("\n------------------------------------------");
            System.out.printf(" %d. Cliente: %s\n", i + 1, fi.getCliente().getNome());
            System.out.printf(" Idade: %d anos\n", fi.getCliente().getIdade());
            System.out.printf(" Renda: R$ %.2f\n", fi.getCliente().getRendaMensal());
            System.out.printf(" Valor do imovel: R$ %.2f\n", fi.getValorBem());
            System.out.printf(" Entrada (20%%): R$ %.2f\n", fi.calcularEntrada());
            
            if (fi.verificarAprovacao()) {
                System.out.println(" Status: OK APROVADO");
                // Mostrar detalhes do financiamento aprovado
                double parcelaMax = fi.calcularParcela(fi.getParcelasMaximas());
                System.out.printf(" Parcela maxima: R$ %.2f\n", parcelaMax);
                System.out.printf(" Limite renda (30%%): R$ %.2f\n", fi.getCliente().getRendaMensal() * 0.30);
            } else {
                System.out.println(" Status: X REPROVADO");
                System.out.printf(" Motivo: %s\n", fi.getMotivoReprovacao());
            }
            System.out.println("------------------------------------------");
        }
        
        System.out.printf("\nTotal de financiamentos: %d\n", imoveis.size());
    }
    
    private static void listarFinanciamentosVeiculos() {
        limparConsole();
        System.out.println("==========================================");
        System.out.println("    FINANCIAMENTOS DE VEICULOS");
        System.out.println("==========================================");
        
        if (veiculos.isEmpty()) {
            System.out.println("\nNenhum financiamento de veiculo cadastrado.");
            return;
        }
        
        for (int i = 0; i < veiculos.size(); i++) {
            FinanciamentoVeiculo fv = veiculos.get(i);
            System.out.println("\n------------------------------------------");
            System.out.printf(" %d. Cliente: %s\n", i + 1, fv.getCliente().getNome());
            System.out.printf(" Idade: %d anos\n", fv.getCliente().getIdade());
            System.out.printf(" Renda: R$ %.2f\n", fv.getCliente().getRendaMensal());
            System.out.printf(" Valor do veiculo: R$ %.2f\n", fv.getValorBem());
            System.out.printf(" Entrada (10%%): R$ %.2f\n", fv.calcularEntrada());
            
            if (fv.verificarAprovacao()) {
                System.out.println(" Status: OK APROVADO");
                // Mostrar detalhes do financiamento aprovado
                double parcelaMax = fv.calcularParcela(fv.getParcelasMaximas());
                System.out.printf(" Parcela maxima: R$ %.2f\n", parcelaMax);
                System.out.printf(" Limite renda (20%%): R$ %.2f\n", fv.getCliente().getRendaMensal() * 0.20);
            } else {
                System.out.println(" Status: X REPROVADO");
                System.out.printf(" Motivo: %s\n", fv.getMotivoReprovacao());
            }
            System.out.println("------------------------------------------");
        }
        
        System.out.printf("\nTotal de financiamentos: %d\n", veiculos.size());
    }
}