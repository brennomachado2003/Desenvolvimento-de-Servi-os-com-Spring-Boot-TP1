package com.Tp1.calculadora.Service;

import com.Tp1.calculadora.Interface.ICalculadora;
import lombok.Data;
import org.springframework.stereotype.Service;

@Service
public class CalculadoraService implements ICalculadora {
    @Override
    public double soma(double a, double b) {
        return a + b;
    }
    @Override
    public double subtracao(double a, double b) {
        return a - b;
    }
    @Override
    public double multiplicacao(double a, double b) {
        return a * b;
    }
    @Override
    public double divisao(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisão por zero");
        }
        return a/b;
    }
    @Override
    public double exponenciacao(double a, double b) {
        return Math.pow(a, b);
    }

}
