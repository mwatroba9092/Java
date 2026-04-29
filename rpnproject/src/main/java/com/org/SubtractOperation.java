package com.org;

public class SubtractOperation implements Operation {
    @Override
    public void execute(Stack<Integer> stack) {
        int right = stack.pop();
        int left = stack.pop();
        stack.push(left - right);
    }
}