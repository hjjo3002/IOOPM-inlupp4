package org.ioopm.calculator.ast;

public class Negation extends Unary {

    public Negation(SymbolicExpression lhs) {
        super(lhs);
    }

    @Override
    public String getName() {
        return "-";
    }

    

    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visit(this);
    }
}