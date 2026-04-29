package com.org;

public class DivideOperation implements Operation {
    @Override
    public void execute(Stack<Integer> stack) {
        int right = stack.pop();
        int left = stack.pop();
        
        if (right == 0) {
            throw new ArithmeticException("Błąd: Dzielenie przez zero!");
        }
        
        stack.push(left / right);
    }
}