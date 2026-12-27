package org.ioopm.calculator.ast;

import java.util.ArrayDeque;
import java.util.Deque;

public class EnvironmentStack extends Environment {
    private final Deque<Environment> deque = new ArrayDeque<>();

    public EnvironmentStack(Environment global) {
        deque.push(global);
    }

    public Deque<Environment> getStack() {
        return deque;
    }

    public void pushEnvironment() {
        deque.push(new Environment());
    }

    public void popEnvironment() {
        if (deque.size() <= 1) {
            throw new IllegalStateException("Cannot pop global environment");
        }
        deque.pop();
    }

    @Override
    public SymbolicExpression put(Variable variable, SymbolicExpression value) {
        // System.out.println("Stack size: " + deque.size());
        // System.out.println("value: " + variable + " = " + value);

        return deque.peek().put(variable, value);
    }

    @Override
    public SymbolicExpression get(Object variable) {
        for (Environment env : deque) {
            if (env.containsKey(variable)) {
                SymbolicExpression value = env.get(variable);
                return value;
            }
        }
        return null;
    }

    @Override
    public boolean containsKey(Object key) {
        for (Environment env : deque) {
            if (env.containsKey(key)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public FunctionDeclaration getFunction(String name) {
        return deque.getLast().getFunction(name);
    }

    @Override
    public void addFunction(FunctionDeclaration function) {
        deque.getLast().addFunction(function);
    }
}