class ContaBancaria {

    private String numeroConta;
    private String titular;
    private double saldo;

    public ContaBancaria() {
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
            System.out.println("Depósito de R$" + String.format("%.2f", valor) + " realizado!");
        } else {
            System.out.println("Erro: valor de depósito inválido.");
        }
    }

    public void sacar(double valor) {
        if (valor > 0) {
            if (valor <= saldo) {
                saldo -= valor;
                System.out.println("Saque de R$" + String.format("%.2f", valor) + " realizado!");
            } else {
                System.out.println("Erro: saldo insuficiente!");
            }
        } else {
            System.out.println("Erro: valor de saque inválido.");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria();

        conta.setNumeroConta("12345-6");
        conta.setTitular("Samuel");

        conta.depositar(1000);
        conta.depositar(-50);

        conta.sacar(200);
        conta.sacar(2000);
        conta.sacar(-10);

        System.out.println("Saldo final: R$" + conta.getSaldo());
    }
}
