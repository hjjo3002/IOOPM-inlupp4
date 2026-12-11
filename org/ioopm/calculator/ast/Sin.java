package org.ioopm.calculator.ast;

public class Sin extends Unary {

    public Sin(SymbolicExpression lhs) {
        super(lhs);
    }

    @Override
    public String getName() {
        return "Sin";
    }

    @Override
    public SymbolicExpression eval(Environment enviroment) {
        SymbolicExpression lhs = this.getLhs().eval(enviroment);
        if (lhs.isConstant()) {
            return new Constant(Math.sin(lhs.getValue()));
        } else {
            return new Sin(lhs);
        }
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visit(this);
    }
}