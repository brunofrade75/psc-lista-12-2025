class ContaBancaria {
    
    private String numeroConta;
    private String titular;
    private double saldo;

    public ContaBancaria(String numeroConta, String titular) {
        setNumeroConta(numeroConta);
        setTitular(titular);
        this.saldo = 0.0; 
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(String numeroConta) {
        if (numeroConta != null && !numeroConta.isEmpty()) {
            this.numeroConta = numeroConta;
        } else {
            System.out.println("Erro: Número da conta não pode ser nulo ou vazio.");
        }
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        if (titular != null && !titular.isEmpty()) {
            this.titular = titular;
        } else {
            System.out.println("Erro: Titular não pode ser nulo ou vazio.");
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$" + String.format("%.2f", valor) + " realizado com sucesso!");
        } else {
            System.out.println("Erro: Valor de depósito inválido.");
        }
    }

    public void sacar(double valor) {
        if (valor > 0) {
            if (valor <= saldo) {
                saldo -= valor;
                System.out.println("Saque de R$" + String.format("%.2f", valor) + " realizado com sucesso!");
            } else {
                System.out.println("Erro: Saldo insuficiente para saque.");
            }
        } else {
            System.out.println("Erro: Valor de saque inválido.");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        ContaBancaria minhaConta = new ContaBancaria("12345-6", "João Silva");

        System.out.println("--- Informações da Conta ---");
        System.out.println("Número da Conta: " + minhaConta.getNumeroConta());
        System.out.println("Titular: " + minhaConta.getTitular());
        System.out.println("Saldo Inicial: R$" + String.format("%.2f", minhaConta.getSaldo()));

        minhaConta.depositar(1000.00);
        System.out.println("Saldo após depósito: R$" + String.format("%.2f", minhaConta.getSaldo()));

        minhaConta.sacar(200.50);
        System.out.println("Saldo após saque: R$" + String.format("%.2f", minhaConta.getSaldo()));

        minhaConta.sacar(900.00);
        System.out.println("Saldo atual: R$" + String.format("%.2f", minhaConta.getSaldo()));

        minhaConta.depositar(-50.00); 
        minhaConta.sacar(-10.00);    

        minhaConta.setTitular("");
        minhaConta.setNumeroConta(null);

        System.out.println("\n--- Informações Finais da Conta ---");
        System.out.println("Número da Conta: " + minhaConta.getNumeroConta());
        System.out.println("Titular: " + minhaConta.getTitular());
        System.out.println("Saldo Final: R$" + String.format("%.2f", minhaConta.getSaldo()));
    }
}
