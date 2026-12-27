package org.ioopm.calculator.ast;

import java.util.*;

public class Sequence extends SymbolicExpression {
    public final List<SymbolicExpression> expressions;

    public Sequence(List<SymbolicExpression> expressions) {
        if (expressions == null) {
            throw new IllegalArgumentException("sequence cannot be empty");
        }
        this.expressions = new ArrayList<>(expressions);
    }

    public void addToSequence(SymbolicExpression expression) {
        this.expressions.add(expression);
    }

    public List<SymbolicExpression> getExpressions() {
        return this.expressions;
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visit(this);
    }

    public boolean equals(Object other) {
        if (other instanceof Sequence) {
            return equals((Sequence) other);
        }
        return false;
    }

    public boolean equals(Sequence other) {
        return this.expressions.equals(other.expressions);
    }

    @Override
    public int hashCode() {
        return expressions.hashCode();
    }

}