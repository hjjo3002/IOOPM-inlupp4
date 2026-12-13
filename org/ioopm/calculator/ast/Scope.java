package org.ioopm.calculator.ast;

public class Scope extends SymbolicExpression{
    private SymbolicExpression symbolicExpression;

    public Scope(SymbolicExpression symbolicExpression){
        this.symbolicExpression = symbolicExpression;
    }

    public SymbolicExpression getExpression(){
        return this.symbolicExpression;
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visit(this);
    }

    

    public boolean equals(Object other) {
        if (other instanceof Scope) {
            return equals((Scope) other);
        }
        return false;
    }

    public boolean equals(Scope other) {
        return this.symbolicExpression.equals(other.symbolicExpression);
    }
}