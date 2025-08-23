package sistema.financiamento;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.IOException;

public class SistemaFinanciamento {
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
            System.out.println("\nPressione Enter para continuar...");
            scanner.nextLine();
            scanner.nextLine();
            return;
        }
        
        // Armazenar o número de parcelas escolhido
        financiamento.setParcelasEscolhidas(parcelas);
        
        // Verificar aprovação com o número de parcelas escolhido
        if (!((FinanciamentoImovel) financiamento).verificarAprovacaoComParcelas(parcelas)) {
            System.out.println("\nX FINANCIAMENTO REPROVADO!");
            System.out.println("Motivo: " + ((FinanciamentoImovel) financiamento).getMotivoReprovacaoComParcelas(parcelas));
            System.out.println("\nPressione Enter para continuar...");
            scanner.nextLine();
            scanner.nextLine();
            return;
        }
        
        imoveis.add(financiamento);
        
        exibirResultado(financiamento, parcelas);
        
        // Pausa para o usuário ver o resultado
        System.out.println("\nPressione Enter para continuar...");
        scanner.nextLine();
        scanner.nextLine();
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
            System.out.println("\nPressione Enter para continuar...");
            scanner.nextLine();
            scanner.nextLine();
            return;
        }
        
        // Armazenar o número de parcelas escolhido
        financiamento.setParcelasEscolhidas(parcelas);
        
        // Verificar aprovação com o número de parcelas escolhido
        if (!((FinanciamentoVeiculo) financiamento).verificarAprovacaoComParcelas(parcelas)) {
            System.out.println("\nX FINANCIAMENTO REPROVADO!");
            System.out.println("Motivo: " + ((FinanciamentoVeiculo) financiamento).getMotivoReprovacaoComParcelas(parcelas));
            System.out.println("\nPressione Enter para continuar...");
            scanner.nextLine();
            scanner.nextLine();
            return;
        }
        
        veiculos.add(financiamento);
        
        exibirResultado(financiamento, parcelas);
        
        // Pausa para o usuário ver o resultado
        System.out.println("\nPressione Enter para continuar...");
        scanner.nextLine();
        scanner.nextLine();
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
        System.out.printf("Valor total a pagar: R$ %.2f\n", 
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
        
        int aprovados = 0;
        int reprovados = 0;
        
        for (int i = 0; i < imoveis.size(); i++) {
            FinanciamentoImovel fi = imoveis.get(i);
            System.out.println("\n------------------------------------------");
            System.out.printf(" %d. Cliente: %s\n", i + 1, fi.getCliente().getNome());
            System.out.printf("    Idade: %d anos\n", fi.getCliente().getIdade());
            System.out.printf("    Renda: R$ %.2f\n", fi.getCliente().getRendaMensal());
            System.out.printf("    Valor: R$ %.2f\n", fi.getValorBem());
            System.out.printf("    Entrada: R$ %.2f\n", fi.calcularEntrada());
            
            if (fi.getParcelasEscolhidas() > 0) {
                // Financiamento com parcelas definidas
                if (fi.verificarAprovacaoComParcelas(fi.getParcelasEscolhidas())) {
                    System.out.println("    Status: OK APROVADO");
                    System.out.printf("    Parcelas: %d\n", fi.getParcelasEscolhidas());
                    System.out.printf("    Valor da parcela: R$ %.2f\n", fi.calcularParcela(fi.getParcelasEscolhidas()));
                    aprovados++;
                } else {
                    System.out.println("    Status: X REPROVADO");
                    System.out.printf("    Motivo: %s\n", fi.getMotivoReprovacaoComParcelas(fi.getParcelasEscolhidas()));
                    reprovados++;
                }
            } else {
                // Financiamento sem parcelas definidas (caso antigo)
                if (fi.verificarAprovacao()) {
                    System.out.println("    Status: OK APROVADO");
                    aprovados++;
                } else {
                    System.out.println("    Status: X REPROVADO");
                    System.out.printf("    Motivo: %s\n", fi.getMotivoReprovacao());
                    reprovados++;
                }
            }
            System.out.println("------------------------------------------");
        }
        
        System.out.println("\n==========================================");
        System.out.printf("Total de financiamentos: %d\n", imoveis.size());
        System.out.printf("Total aprovados: %d\n", aprovados);
        System.out.printf("Total reprovados: %d\n", reprovados);
        System.out.println("==========================================");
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
        
        int aprovados = 0;
        int reprovados = 0;
        
        for (int i = 0; i < veiculos.size(); i++) {
            FinanciamentoVeiculo fv = veiculos.get(i);
            System.out.println("\n------------------------------------------");
            System.out.printf(" %d. Cliente: %s\n", i + 1, fv.getCliente().getNome());
            System.out.printf("    Idade: %d anos\n", fv.getCliente().getIdade());
            System.out.printf("    Renda: R$ %.2f\n", fv.getCliente().getRendaMensal());
            System.out.printf("    Valor: R$ %.2f\n", fv.getValorBem());
            System.out.printf("    Entrada: R$ %.2f\n", fv.calcularEntrada());
            
            if (fv.getParcelasEscolhidas() > 0) {
                // Financiamento com parcelas definidas
                if (fv.verificarAprovacaoComParcelas(fv.getParcelasEscolhidas())) {
                    System.out.println("    Status: OK APROVADO");
                    System.out.printf("    Parcelas: %d\n", fv.getParcelasEscolhidas());
                    System.out.printf("    Valor da parcela: R$ %.2f\n", fv.calcularParcela(fv.getParcelasEscolhidas()));
                    aprovados++;
                } else {
                    System.out.println("    Status: X REPROVADO");
                    System.out.printf("    Motivo: %s\n", fv.getMotivoReprovacaoComParcelas(fv.getParcelasEscolhidas()));
                    reprovados++;
                }
            } else {
                // Financiamento sem parcelas definidas (caso antigo)
                if (fv.verificarAprovacao()) {
                    System.out.println("    Status: OK APROVADO");
                    aprovados++;
                } else {
                    System.out.println("    Status: X REPROVADO");
                    System.out.printf("    Motivo: %s\n", fv.getMotivoReprovacao());
                    reprovados++;
                }
            }
            System.out.println("------------------------------------------");
        }
        
        System.out.println("\n==========================================");
        System.out.printf("Total de financiamentos: %d\n", veiculos.size());
        System.out.printf("Total aprovados: %d\n", aprovados);
        System.out.printf("Total reprovados: %d\n", reprovados);
        System.out.println("==========================================");
    }
}
