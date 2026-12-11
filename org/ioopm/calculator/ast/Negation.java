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
    public SymbolicExpression eval(Environment enviroment) {
        SymbolicExpression lhs = this.getLhs().eval(enviroment);
        if (lhs.isConstant()) {
            return new Constant(-lhs.getValue());
        } else {
            return new Negation(lhs); // new constant???
        }
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visit(this);
    }
}