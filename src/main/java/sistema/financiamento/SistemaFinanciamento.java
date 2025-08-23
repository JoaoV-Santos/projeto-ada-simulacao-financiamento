package sistema.financiamento;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaFinanciamento {
    private static List<FinanciamentoImovel> imoveis = new ArrayList<>();
    private static List<FinanciamentoVeiculo> veiculos = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        int opcao;
        
        do {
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
    
    private static void exibirMenu() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1 - Financiamento de Imovel");
        System.out.println("2 - Financiamento de Veiculo");
        System.out.println("3 - Listar Financiamentos de Imoveis");
        System.out.println("4 - Listar Financiamentos de Veiculos");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opcao: ");
    }
    
    private static void processarFinanciamentoImovel() {
        System.out.println("\n=== FINANCIAMENTO DE IMOVEL ===");
        
        Cliente cliente = coletarDadosCliente();
        System.out.print("Digite o valor do imovel: ");
        double valorImovel = scanner.nextDouble();
        
        FinanciamentoImovel financiamento = new FinanciamentoImovel(cliente, valorImovel);
        imoveis.add(financiamento);
        
        exibirResultado(financiamento);
    }
    
    private static void processarFinanciamentoVeiculo() {
        System.out.println("\n=== FINANCIAMENTO DE VEICULO ===");
        
        Cliente cliente = coletarDadosCliente();
        System.out.print("Digite o valor do veiculo: ");
        double valorVeiculo = scanner.nextDouble();
        
        FinanciamentoVeiculo financiamento = new FinanciamentoVeiculo(cliente, valorVeiculo);
        veiculos.add(financiamento);
        
        exibirResultado(financiamento);
    }
    
    private static Cliente coletarDadosCliente() {
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();
        
        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();
        
        System.out.print("Digite sua renda mensal: ");
        double renda = scanner.nextDouble();
        
        return new Cliente(nome, idade, renda);
    }
    
    private static void exibirResultado(Financiamento financiamento) {
        if (financiamento.verificarAprovacao()) {
            System.out.println("\nFinanciamento Aprovado!");
            System.out.printf("Entrada minima: R$ %.2f\n", financiamento.calcularEntrada());
            System.out.printf("Valor financiado: R$ %.2f\n", 
                financiamento.getValorBem() - financiamento.calcularEntrada());
            System.out.printf("Numero de parcelas: %d\n", financiamento.calcularParcelas());
            System.out.printf("Valor da parcela: R$ %.2f\n", financiamento.calcularParcela());
        } else {
            System.out.println("\nFinanciamento Reprovado!");
            System.out.println("Motivo: " + financiamento.getMotivoReprovacao());
        }
    }
    
    private static void listarFinanciamentosImoveis() {
        System.out.println("\n=== FINANCIAMENTOS DE IMOVEIS ===");
        
        if (imoveis.isEmpty()) {
            System.out.println("Nenhum financiamento de imovel cadastrado.");
            return;
        }
        
        for (int i = 0; i < imoveis.size(); i++) {
            FinanciamentoImovel fi = imoveis.get(i);
            System.out.printf("\n%d. Cliente: %s\n", i + 1, fi.getCliente().getNome());
            System.out.printf("   Valor do imovel: R$ %.2f\n", fi.getValorBem());
            
            if (fi.verificarAprovacao()) {
                System.out.println("   Status: Aprovado OK");
            } else {
                System.out.println("   Status: Reprovado X");
                System.out.println("   Motivo: " + fi.getMotivoReprovacao());
            }
        }
    }
    
    private static void listarFinanciamentosVeiculos() {
        System.out.println("\n=== FINANCIAMENTOS DE VEICULOS ===");
        
        if (veiculos.isEmpty()) {
            System.out.println("Nenhum financiamento de veiculo cadastrado.");
            return;
        }
        
        for (int i = 0; i < veiculos.size(); i++) {
            FinanciamentoVeiculo fv = veiculos.get(i);
            System.out.printf("\n%d. Cliente: %s\n", i + 1, fv.getCliente().getNome());
            System.out.printf("   Valor do veiculo: R$ %.2f\n", fv.getValorBem());
            
            if (fv.verificarAprovacao()) {
                System.out.println("   Status: Aprovado OK");
            } else {
                System.out.println("   Status: Reprovado X");
                System.out.println("   Motivo: " + fv.getMotivoReprovacao());
            }
        }
    }
}
