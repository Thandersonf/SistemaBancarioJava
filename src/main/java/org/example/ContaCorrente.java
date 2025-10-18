package org.example;

public class ContaCorrente extends Conta {
    private double limitChequeEspecial;

    public ContaCorrente(int numDaConta, Cliente cliente, double limite) {
        super(numDaConta, cliente);
        this.limitChequeEspecial = limite;
    }

    public double getLimitChequeEspeciall() {
        return limitChequeEspecial;
    }

    public void setLimitChequeEspecial(double ChequeEspecial) {
        this.limitChequeEspecial = limitChequeEspecial;
    }

    public boolean pegarCheque(double valor){
        return true;
    }

    @Override
    public boolean sacar(double valor){

        double saldoDisponivel = this.saldo + this.limitChequeEspecial;

        if(valor > saldoDisponivel){
            System.out.println("Saque não permitido. Saque e limite insuficientes.\n");
            return false;
        }
        this.saldo -= valor;
        this.registrarTransacao("Saque de %.2f realizado %d".formatted(valor, numDaConta));
        System.out.printf("Saque no valor de R$ %.2f realizado com sucesso.\n", valor);
        return true;
    }

    @Override
    public boolean saldo(double saldo) {
        return false;
    }
}
