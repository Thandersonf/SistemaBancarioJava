package org.example;

import org.example.Cliente;
import org.example.Conta;
import org.example.ContaCorrente;
import org.example.ContaPoupanca;

public class Main {
    public static void main(String[] args) {
        // Criando clientes
        Cliente clienteThanderson = new Cliente("Thanderson Correia", "147.258.369-79");
        Cliente clienteMaria = new Cliente("Maria Clara", "026.159.357-45");

        // Criando contas usando polimorfismo
        Conta ccThanderson = new ContaCorrente(101, clienteThanderson, 1000.0);
        Conta cpMaria = new ContaPoupanca(202, clienteMaria);

        // Operações na conta corrente de Thanderson
        System.out.println("=== Operações na Conta Corrente de " + ccThanderson.cliente.getNome() + " ===");
        ccThanderson.depositar(2500);
        ccThanderson.sacar(500);
        ccThanderson.sacar(2950); // Tentativa de saque maior que saldo + limite
        ccThanderson.sacar(2900); // Saque usando o limite

        System.out.println();

        // Operações na conta poupança da Maria
        System.out.println("=== Operações na Conta Poupança de " + cpMaria.cliente.getNome() + " ===");
        cpMaria.depositar(5000);
        // Para chamar um método específico de ContaPoupanca, precisamos de um "cast"
        if (cpMaria instanceof ContaPoupanca) {
            ((ContaPoupanca) cpMaria).aplicarRendimento();
        }
        cpMaria.sacar(1000);

        System.out.println("\n=== Transferência ===");
        // Thanderson transfere 100 para Maria
        ccThanderson.transferir(100, cpMaria);

        System.out.println("\n=== Extratos Finais ===");
        ccThanderson.extrato();
        cpMaria.extrato();
    }
}