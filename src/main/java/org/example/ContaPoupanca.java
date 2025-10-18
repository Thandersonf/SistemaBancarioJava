package org.example;

public class ContaPoupanca extends Conta {
    private double taxaRendimento = 0.005;

    public ContaPoupanca(int numDaConta, Cliente cliente) {
        super(numDaConta, cliente);
    }

    @Override
    public boolean saldo(double saldo) {

        return false;
    }
    @Override
    public boolean sacar(double valor){

        if(valor <= 0 ){
            System.out.println("Saque não permitido. Valor inválido.\n");
            return false;
        }
        this.saldo -= valor;
        this.registrarTransacao("Saque de %.2f".formatted(valor));
        System.out.printf("Saque no valor de R$ %.2f realizado com sucesso.\n", valor);
        return true;
    }

    public void aplicarRendimento(){
        double rendimento = this.saldo * this.taxaRendimento;
        this.saldo += rendimento;
        this.registrarTransacao("Rendimento de %.2f".formatted(rendimento));
        System.out.printf("Rendimento aplicado de %.2f com sucesso.\n", rendimento);
    }
}

