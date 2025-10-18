package org.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;

public abstract class Conta {
    protected double saldo;
    protected int numDaConta;
    protected String agencia;
    protected Cliente cliente;
    protected ArrayList<String> historico;

    private static final String AGENCIA = "0002";
    public Conta(int numDaConta, Cliente cliente){
        this.agencia = AGENCIA;
        this.numDaConta = numDaConta;
        this.cliente = cliente;
        this.saldo = 0.00;
        this.historico = new ArrayList<>();
    }

    public double getSaldo() {
        return saldo;
    }


    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public int getNumDaConta() {
        return numDaConta;
    }

    public void setNumDaConta(int numDaConta) {
        this.numDaConta = numDaConta;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public abstract boolean saldo(double saldo);

    public boolean sacar(double valor){
        if(valor <= 0) {
            System.out.println("Impossivel sacar esse valor.\n");
            return false;
        }

        if(this.getSaldo() >= valor){
            this.setSaldo(this.getSaldo() - valor);
            System.out.println("Saque no valor de R$" + valor + " efetuado com sucesso.\n");
            return true;
        }else{
            System.out.println("Saldo insuficiente.\n");
            return false;
        }

    }


    public boolean depositar(double valor){
        if(valor <= 0){
            System.out.println("Impossivel depositar esse valor.\n");
            return false;
        }
        this.setSaldo(this.getSaldo() + valor);
        this.registrarTransacao("Deposito de R$ %.2f.\n".formatted(valor));
        System.out.println("Deposito realizado com sucesso.\n");
        return true;

    }

    public void transferir(double valor, Conta contaDestino){
        boolean saqueRealizado = this.sacar(valor);

        if(saqueRealizado){
            contaDestino.depositar(valor);

            this.registrarTransacao("Transferência de R$ %.2f para a conta %d\n".formatted(valor, contaDestino.getNumDaConta()));
            System.out.println("Transferência realizada com sucesso!\n");
        }else{
            System.out.println("Falha na transferência: saldo insuficiente\n");
        }
    }

    public void extrato(){
        System.out.println();
        System.out.println("-----------------------------------");
        System.out.printf("EXTRATO - CONTA %d\n", this.numDaConta);
        System.out.println(this.cliente);
        System.out.println("-----------------------------------");
        if(this.historico.isEmpty()){
            System.out.println("Não há movimentações nessa conta.\n");

        }else{
            for(String transacao : this.historico){
                System.out.println(transacao);
            }
        }
        System.out.printf("\nSALDO ATUAL: R$ %.2f\n", this.saldo);
        System.out.println("-----------------------------------");


    }

    protected void registrarTransacao(String mensagem){
        String dataHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        this.historico.add(dataHora + " - " + mensagem);
    }
}
