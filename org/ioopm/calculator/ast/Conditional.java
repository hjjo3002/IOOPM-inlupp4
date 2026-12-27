package org.ioopm.calculator.ast;

public class Conditional extends SymbolicExpression {
    private SymbolicExpression lhs;
    private SymbolicExpression rhs;
    private String operator;
    private Scope takeIf;
    private Scope takeElse;

    public Conditional(SymbolicExpression lhs, SymbolicExpression rhs, String op, Scope takeIf, Scope takeElse) {
        this.lhs = lhs;
        this.rhs = rhs;
        this.operator = op;
        this.takeIf = takeIf;
        this.takeElse = takeElse;
    }

    public SymbolicExpression getLhs(){
        return this.lhs;
    }

    public SymbolicExpression getRhs(){
        return this.rhs;
    }

    public String getOperator(){
        return operator;
    }

    public Scope getIf(){
        return this.takeIf;
    }

    public Scope getElse(){
        return this.takeElse;
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visit(this);
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Conditional) {
            return equals((Conditional) other);
        }
        return false;
    }

    public boolean equals(Conditional other) {
        return this.toString().compareTo(other.toString()) == 0;
    }

}