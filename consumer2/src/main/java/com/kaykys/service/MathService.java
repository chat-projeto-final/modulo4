package com.kaykys.service;

import org.springframework.stereotype.Service;

import com.kaykys.entity.MathCalculation;

@Service
public class MathService {

    public double calculate(MathCalculation calculation) {
        return switch (calculation.operation()) {
            case "+" -> calculation.number1() + calculation.number2();
            case "-" -> calculation.number1() - calculation.number2();
            case "*" -> calculation.number1() * calculation.number2();
            case "/" -> calculation.number1() / calculation.number2();
            default -> throw new IllegalArgumentException("Unsupported operation, use +, -, * or /");
        };
    }
}
