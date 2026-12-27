package org.ioopm.calculator.ast;

public class FunctionCallChecker extends BasicVisitor {

    private Environment env;

    public boolean check(SymbolicExpression expression, Environment env) {
        this.env = env;

        try {
            expression.accept(this);
            return true;
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public SymbolicExpression visit(FunctionCall n) {
        FunctionDeclaration function = env.getFunction(n.getName());

        if (function == null) {
            throw new RuntimeException("Unknown function");
        }

        if (n.getArguments().size() != function.getParameters().size()) {
            throw new RuntimeException("Incorrect number of arguments");
        }

        return null;
    }
}
