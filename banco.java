package aula01;

import java.util.*;

class Conta {
    public String titular;
    public double saldo;
    public double limite;
    public boolean ativa;

    public Conta(final String titular, final double saldo, final double limite) {
    	this.titular = (titular == null || titular.isEmpty()) ? "Sem Nome" : titular;
        this.saldo = saldo;
        this.limite = limite;
        this.ativa = true;
    }

    public void sacar(double valor) {
        if (valor < 0) {
            System.out.println("Erro: valor negativo");
        }
        saldo -= valor; 
    }

    public void depositar(double valor) {
        saldo += valor;
    }

    public void desativar() {
        ativa = false;
    }

    public double calcularJuros(double taxa) {
        return saldo / taxa; 
    }

    public void exibirDados() {
        System.out.println("Titular: " + titular + " | Saldo: " + saldo);
    }
}

public class aula01 {
    static List<Conta> contas = new ArrayList<>();

    public static void main(String[] args) {
        inicializarContas();
        menuPrincipal();
    }

    static void inicializarContas() {
        contas.add(new Conta("Italo", 1000, 500));
        contas.add(new Conta("Maria", 2000, 1000));
        contas.add(new Conta("José", -200, 300)); 
        contas.add(new Conta(null, 500, 0)); 
    }

    public static void menuPrincipal() {
        // Usando try-with-resources para garantir o fechamento automático do Scanner
        try (Scanner sc = new Scanner(System.in)) {
            int opcao = 0;
            while (opcao != 5) {
                System.out.println("\n=== MENU ===");
                System.out.println("1 - Listar Contas");
                System.out.println("2 - Sacar");
                System.out.println("3 - Depositar");
                System.out.println("4 - Calcular Juros");
                System.out.println("5 - Sair");
                opcao = sc.nextInt();

                switch (opcao) {
                    case 1:
                        listarContas();
                        break;
                    case 2:
                        System.out.print("ID da conta: ");
                        int idSaque = sc.nextInt();
                        if (idSaque < 0 || idSaque >= contas.size()) {
                            System.out.println("ID inválido");
                            break;
                        }
                        System.out.print("Valor: ");
                        double valorSaque = sc.nextDouble();
                        contas.get(idSaque).sacar(valorSaque);
                        break;
                    case 3:
                        System.out.print("ID da conta: ");
                        int idDep = sc.nextInt();
                        if (idDep < 0 || idDep >= contas.size()) {
                            System.out.println("ID inválido");
                            break;
                        }
                        System.out.print("Valor: ");
                        double valorDep = sc.nextDouble();
                        contas.get(idDep).depositar(valorDep);
                        break;
                    case 4:
                        System.out.print("Informe a taxa de juros: ");
                        double taxa = sc.nextDouble();
                        for (Conta c : contas) {
                            System.out.println("Juros para " + c.titular + ": " + c.calcularJuros(taxa));
                        }
                        break;
                    case 5:
                        System.out.println("Saindo...");
                        break;
                    default:
                        System.out.println("Opção inválida");
                }
            }
        }
            }


    static void listarContas() {
        System.out.println("=== CONTAS CADASTRADAS ===");
        for (int i = 0; i < contas.size(); i++) {
            Conta c = contas.get(i);
            System.out.println("ID " + i + ": " + c.titular + " | Saldo: " + c.saldo);
        }
    }
}



2 - Java

1. A estrutura de classes reflete os princípios de encapsulamento e responsabilidade única?
Parcialmente a classe conta possui algum encapsulamento.

2. Os métodos possuem escopo e propósito bem definidos?
A maioria sim, mas o método MenuPrincipal está sobrecarregado. 

3. O código lida adequadamente com condições excepcionais e entradas inválidas?
Não. O código não valida entradas ou trata exceções adequadamente.

4. As dependências entre classes e objetos estão documentadas e justificadas?
Não, as dependências da classe banco e classe conta não estão documentadas

5. Existem possíveis violações de regras de negócio implícitas no código?
Sim. Não há controle de saques além do saldo disponível, o que compromete a integridade financeira.

6. O gerenciamento de recursos (memória, scanner, conexões) é realizado de forma segura?
Parcialmente. O Scanner é fechado, mas o código não é seguro contra exceções.

7. Há práticas de logging ou auditoria implementadas para rastrear ações críticas?
Não. Não há registro de ações críticas ou logs.

8. As operações financeiras seguem critérios claros de consistência?
Não. O código permite saques sem checar se o saldo é suficiente.

9. O sistema é resiliente a entradas nulas ou inesperadas?
Não. O código não valida entradas nulas ou inesperadas.

10. Há controle de fluxo adequado entre as operações de menu e as chamadas de método?
Parcialmente. O fluxo é simples, mas falta tratamento de exceções.

11. As exceções são tratadas de forma específica ou genérica?
Não. Não há tratamento de exceções no código.

12. O design orientado a objetos favorece a reutilização e testes?
Não. A lógica de negócios está misturada com a interface, dificultando a reutilização e testes.

13. Há algum ponto em que a ausência de validação possa comprometer a integridade de dados?
Sim. A ausência de validação pode corromper os dados (ex.: saques sem saldo).

14. O código segue convenções de estilo e padronização da linguagem?
Sim, mas falta documentação e organização de código.

15. As decisões de implementação estão alinhadas com princípios de engenharia de software segura?
Não. O código não adota boas práticas de segurança, como validações e controle de exceções.

