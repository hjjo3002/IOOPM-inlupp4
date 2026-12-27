package org.ioopm.calculator.ast;

import java.util.*;

public class FunctionCall extends SymbolicExpression {
    private String name;
    private List<SymbolicExpression> args;

    public FunctionCall(String name, List<SymbolicExpression> args) {
        this.name = name;
        this.args = new ArrayList<SymbolicExpression>(args);
    }

    public String getName() {
        return this.name;
    }

    public List<SymbolicExpression> getArguments() {
        return this.args;
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visit(this);
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof FunctionCall) {
            FunctionCall func = (FunctionCall) other;

            return this.name.equals(func.name) && this.args.equals(func.args);
        }

        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, args);
    }
}