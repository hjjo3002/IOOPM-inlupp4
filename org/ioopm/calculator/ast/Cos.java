package org.ioopm.calculator.ast;

public class Cos extends Unary{
    
    public Cos(SymbolicExpression lhs){
        super(lhs);
    }
    
    @Override 
    public String getName(){
        return "Cos";
    }

    
    public SymbolicExpression eval(Environment enviroment) {
        SymbolicExpression lhs = this.getLhs().eval(enviroment);
        if (lhs.isConstant()) {
            return new Constant(Math.cos(lhs.getValue()));
        } else {
            return new Cos(lhs);
        }
    }
    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visit(this);
    }
}