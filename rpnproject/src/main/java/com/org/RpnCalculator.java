package com.org;

import java.util.HashMap;
import java.util.Map;

public class RpnCalculator {
    
    private final Map<String, Operation> operations;

    public RpnCalculator() {
        this.operations = new HashMap<>();
        registerOperation("+", new AddOperation());
        registerOperation("-", new SubtractOperation());
        registerOperation("*", new MultiplyOperation());
        registerOperation("/", new DivideOperation());

        registerOperation("sum3", new Sum3Operation());
    }

    public void registerOperation(String symbol, Operation operation) {
        operations.put(symbol, operation);
    }

    public int evaluate(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("Wyrażenie nie może być puste");
        }

        Stack<Integer> stack = new Stack<>();

        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {
            if (operations.containsKey(token)) {
                operations.get(token).execute(stack);
            } else {
                try {
                    stack.push(Integer.parseInt(token));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Nieprawidłowy token: " + token);
                }
            }
        }

        int finalResult = stack.pop();
        
        if (!stack.isEmpty()) {
            throw new IllegalStateException("Nieprawidłowe wyrażenie RPN (za dużo liczb na stosie)");
        }
        
        return finalResult;
    }
}