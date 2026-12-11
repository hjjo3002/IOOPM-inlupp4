package org.ioopm.calculator.ast;

public class Addition extends Binary{
    
    public Addition(SymbolicExpression lhs, SymbolicExpression rhs){
        super(lhs,rhs);
    }

    @Override 
    public String getName(){
        return "+";
    }

    @Override 
    public int getPriority(){
        return 50;
    }

    
    @Override 
    public SymbolicExpression eval(Environment enviroment){
        SymbolicExpression lhs = this.getLhs().eval(enviroment);
        SymbolicExpression rhs = this.getRhs().eval(enviroment);

        if(lhs.isConstant() && rhs.isConstant()){
            return new Constant(rhs.getValue()+lhs.getValue());
        }
        return new Addition(lhs, rhs);
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visit(this);
    }
        
}