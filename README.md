# Cap 6 – Métodos em Java | Fintech

Atividade prática do Capítulo 6 do curso de Java na FIAP, com foco em **organização de código através de métodos**. O projeto simula um sistema financeiro (Fintech) com módulos de gestão de clientes, contas bancárias, catálogo de produtos/serviços, calculadora financeira e controle de gastos.

## Tecnologias

- Java (IntelliJ IDEA)
- Paradigma Orientado a Objetos (sem herança ainda)

## Estrutura do Projeto

```
src/
├── fintech/
│   ├── Cliente.java          # Dados e cadastro do cliente
│   ├── Conta.java            # Operações bancárias (saldo, depósito, saque)
│   ├── ProdutoServico.java   # Produto ou serviço com desconto e contratação
│   ├── Catalogo.java         # Lista de produtos, busca e exibição
│   └── Main.java             # Ponto de entrada – demonstração das funcionalidades
├── calculadora/fintech/
│   ├── Calculadora.java      # Métodos de cálculo financeiro
│   └── Main.java             # Testes da calculadora
└── gastos/fintech/
    ├── Gasto.java            # Registro de gasto com tipo e valor
    ├── TipoGasto.java        # Enum/classe de categorias de gasto
    └── Main.java             # Testes do módulo de gastos
```

## Funcionalidades

- Cadastro de cliente com nome, CPF, e-mail e telefone
- Conta bancária com consulta de saldo, depósito e saque
- Catálogo com adição de itens, listagem, busca por nome e aplicação de desconto
- Contratação de serviços financeiros
- Calculadora financeira com métodos de juros e rendimentos
- Controle de gastos por categoria

## Como Executar

1. Abra o projeto no IntelliJ IDEA (ou qualquer IDE Java)
2. Execute o `Main.java` dentro do pacote desejado (`fintech`, `calculadora` ou `gastos`)
3. Não há dependências externas – apenas Java JDK instalado

## Conceitos Abordados

- Definição e chamada de métodos
- Passagem de parâmetros e retorno de valores
- Encapsulamento com `private` e métodos `get/set`
- Separação de responsabilidades por classe
- Organização de pacotes
