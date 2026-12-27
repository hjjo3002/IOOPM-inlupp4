package org.ioopm.calculator.ast;

public class End extends Command{
    private static final End theInstance = new End();

    private End() {
    }

    public static End instance() {
        return theInstance;
    }

    @Override
    public boolean isVars() {
        return true;
    }

    public String getName() {
        return "End";
    }

    public boolean equals(Object other) {
        if (other instanceof End) {
            return true;
        }
        return false;
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visit(this);
    }
}
