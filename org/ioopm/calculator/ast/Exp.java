package org.ioopm.calculator.ast;

public class Exp extends Unary{
    
    public Exp(SymbolicExpression lhs){
        super(lhs);
    }

    
    @Override 
    public String getName(){
        return "Exp";
    }

    

    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visit(this);
    }
}