/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parcial2;

/**
 *
 * @author elvis
 */


public class ParcialFinal {

    // Operaciones Aritméticas
    public double sumar(double a, double b) {
        return a + b;
    }

    public double restar(double a, double b) {
        return a - b;
    }

    public double multiplicar(double a, double b) {
        return a * b;
    }

    public double dividir(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre cero.");
        }
        return a / b;
    }

    // Conversiones de Temperatura
    public double fahrenheitACelsius(double f) {
        return (f - 32) * 5.0 / 9.0;
    }

    public double celsiusAFahrenheit(double c) {
        return (c * 9.0 / 5.0) + 32;
    }

    // Potencia y Raíz
    public double calcularRaiz(double n) {
        if (n < 0) {
            throw new IllegalArgumentException("No existe raíz de un número negativo.");
        }
        return Math.sqrt(n);
    }

    public double calcularPotencia(double base, double exp) {
        return Math.pow(base, exp);
    }
}