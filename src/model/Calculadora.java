package model;

public class Calculadora {

    private double resultado;

    public Calculadora() {
        this.resultado = 0.0;
    }

    public Calculadora(double resultadoInicial) {
        this.resultado = resultadoInicial;
    }

    public double obterResultado() {
        return resultado;
    }

    public double somar(double numero1, double numero2) {
        this.resultado = numero1 + numero2;
        return this.resultado;
    }
}