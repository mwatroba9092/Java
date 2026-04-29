package com.org;

public class Sum3Operation implements Operation {
    @Override
    public void execute(Stack<Integer> stack) {
        int a = stack.pop();
        int b = stack.pop();
        int c = stack.pop();
        
        stack.push(a + b + c);
    }
}