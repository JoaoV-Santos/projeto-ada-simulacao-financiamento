# Sistema Financiamento

Sistema de simulacao de financiamento desenvolvido em Java seguindo praticas de Programacao Orientada a Objetos.

## Estrutura do Projeto

```
Sistema Financiamento/
├── src/
│   └── main/
│       └── java/
│           └── sistema/
│               └── financiamento/
│                   ├── Cliente.java
│                   ├── Financiamento.java
│                   ├── FinanciamentoImovel.java
│                   ├── FinanciamentoVeiculo.java
│                   └── SistemaFinanciamento.java
├── target/
│   └── (classes compiladas)
└── README.md
```

## Como usar

### Compilacao
```bash
javac -d target src/main/java/sistema/financiamento/*.java
```

### Execucao
```bash
java -cp target sistema.financiamento.SistemaFinanciamento
```

## Funcionalidades

- **Financiamento de Imoveis**: Entrada 20%, juros 8% ao ano, ate 360 parcelas (escolha do usuario)
- **Financiamento de Veiculos**: Entrada 10%, juros 1.5% ao mes, ate 60 parcelas (escolha do usuario)
- **Listagem de financiamentos**: Visualiza todos os financiamentos cadastrados
- **Validacao de regras**: Idade minima, compatibilidade de renda e numero de parcelas

## Regras de Negocio

### Imoveis
- Idade minima: 21 anos
- Entrada: 20% do valor
- Parcela maxima: 30% da renda
- Prazo: ate 360 meses

### Veiculos
- Idade minima: 18 anos
- Entrada: 10% do valor
- Parcela maxima: 20% da renda
- Prazo: ate 60 meses

## Conceitos de POO Aplicados

- **Heranca**: FinanciamentoImovel e FinanciamentoVeiculo herdam de Financiamento
- **Polimorfismo**: Cada tipo de financiamento implementa seus proprios calculos
- **Encapsulamento**: Atributos privados com getters/setters
- **Composicao**: Cliente associado ao Financiamento
