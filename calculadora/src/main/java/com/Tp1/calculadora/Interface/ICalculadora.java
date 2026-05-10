package com.Tp1.calculadora.Interface;

import org.springframework.stereotype.Service;

@Service
public interface ICalculadora {

    public double soma(double a, double b);
    public double subtracao(double a, double b);
    public double multiplicacao(double a, double b);
    public double divisao(double a, double b);
    public double exponenciacao(double a, double b);
}
