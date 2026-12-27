package org.ioopm.calculator.ast;

import java.util.*;

public class FunctionDeclarationChecker extends BasicVisitor {

    private final Deque<Set<Variable>> definedVariables = new ArrayDeque<>();

    public boolean check(FunctionDeclaration function) {
        definedVariables.clear();

        try {
            function.accept(this);
            return true;
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public SymbolicExpression visit(FunctionDeclaration n) {

        if (!definedVariables.isEmpty()) {
            throw new RuntimeException("Nested function");
        }

        if (n.getSequence().getExpressions().isEmpty()) {
            throw new RuntimeException("Empty function");
        }

        definedVariables.push(new HashSet<>());

        try {
            for (Variable parameter : n.getParameters()) {
                if (!definedVariables.peek().add(parameter)) {
                    throw new RuntimeException("Duplicate parameter");
                }
            }

            return super.visit(n);

        } finally {
            definedVariables.pop();
        }
    }

    @Override
    public SymbolicExpression visit(Assignment n) {

        n.getLhs().accept(this);

        if (n.getRhs() instanceof Variable) {
            definedVariables.peek().add((Variable) n.getRhs());
        }

        return null;
    }

    @Override
    public SymbolicExpression visit(Conditional n) {

        checkOperand(n.getLhs());
        checkOperand(n.getRhs());

        return super.visit(n);
    }

    private void checkOperand(SymbolicExpression expression) {

        if (expression instanceof Variable) {

            Variable variable = (Variable) expression;

            if (Constants.namedConstants.containsKey(variable.getName())) {
                return;
            }

            for (Set<Variable> variables : definedVariables) {
                if (variables.contains(variable)) {
                    return;
                }
            }

            throw new RuntimeException(
                    "Undefined variable: " + variable.getName());
        }
    }

    @Override
    public SymbolicExpression visit(Scope n) {

        definedVariables.push(new HashSet<>());

        try {
            return super.visit(n);
        } finally {
            definedVariables.pop();
        }
    }

    @Override
    public SymbolicExpression visit(Quit n) {
        throw new RuntimeException("Command inside function");
    }

    @Override
    public SymbolicExpression visit(Vars n) {
        throw new RuntimeException("Command inside function");
    }

    @Override
    public SymbolicExpression visit(Clear n) {
        throw new RuntimeException("Command inside function");
    }

    @Override
    public SymbolicExpression visit(End n) {
        throw new RuntimeException("Command inside function");
    }
}