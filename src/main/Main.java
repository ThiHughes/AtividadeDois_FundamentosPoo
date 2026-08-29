package main;

import model.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== Exercício 1: Produto =====");
        System.out.println("===== Testando Produto =====");
        new Produto();

        Produto p2 = new Produto("Notebook", 3500.00, 10);
        System.out.println("Produto: " + p2.getNome());
        System.out.println("Valor total em estoque: " + p2.calcularValorEstoque());

        int novaQuantidade = p2.adicionarEstoque(5);
        System.out.println("Nova quantidade após adicionar 5: " + novaQuantidade);
        System.out.println("Novo valor total em estoque: " + p2.calcularValorEstoque());
        System.out.println();

        System.out.println("===== Exercício 2: Funcionario =====");
        System.out.println("===== Testando Funcionario =====");
        new Funcionario();

        Funcionario f2 = new Funcionario("Thiago Monteiro", 60.00, 160);
        System.out.println("Funcionário: " + f2.getNome());
        System.out.println("Salário mensal: " + f2.calcularSalarioMensal());

        double novoSalario = f2.ajustarSalario(10);
        System.out.println("Novo salário-hora após ajuste de 10%: " + novoSalario);
        System.out.println("Novo salário mensal: " + f2.calcularSalarioMensal());
        System.out.println();

        System.out.println("===== Exercício 3: Retangulo =====");
        System.out.println("===== Testando Retangulo =====");
        new Retangulo();

        Retangulo r2 = new Retangulo(5.0, 3.0);
        System.out.println("Área inicial: " + r2.calcularArea());

        double novaArea = r2.aumentarTamanho(8.0, 6.0);
        System.out.println("Nova área após aumentar tamanho: " + novaArea);
        System.out.println();

        System.out.println("===== Exercício 4: ContaCorrente =====");
        System.out.println("===== Testando ContaCorrente =====");
        new ContaCorrente();

        ContaCorrente c2 = new ContaCorrente(1000.00);
        System.out.println("Saldo inicial: " + c2.verificarSaldo());

        double novoSaldo = c2.depositar(500.00);
        System.out.println("Saldo após depósito de 500: " + novoSaldo);
        System.out.println();

        System.out.println("===== Exercício 5: Calculadora =====");
        System.out.println("===== Testando Calculadora =====");
        new Calculadora();

        Calculadora calc2 = new Calculadora(10.0);
        System.out.println("Resultado inicial: " + calc2.obterResultado());

        double soma = calc2.somar(15.0, 27.0);
        System.out.println("Resultado da soma: " + soma);
        System.out.println("Resultado obtido pelo método: " + calc2.obterResultado());
    }
}