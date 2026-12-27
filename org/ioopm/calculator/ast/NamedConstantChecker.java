package org.ioopm.calculator.ast;

public class NamedConstantChecker implements Visitor {

    public boolean check(SymbolicExpression symbolicExpression) {
        try {
            symbolicExpression.accept(this);
            return true;
        } catch (Exception e) {
            System.out.println(e);
            return false;
        }
    }

    // Recurse down the AST tree
    public SymbolicExpression visit(Addition a) {
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        return null; // We never read the result, so we can return whatever
    }

    // When we hit an assignment, make sure to check!
    public SymbolicExpression visit(Assignment a) {
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        if (a.getRhs().isNamedConstant()) { // or maybe you used just isConstant
            throw new RuntimeException(a.getRhs().getName() + " is a named variable");
        }
        return null;
    }

    public SymbolicExpression visit(Subtraction a) {
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        return null; // We never read the result, so we can return whatever
    }

    public SymbolicExpression visit(Multiplication a) {
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        return null; // We never read the result, so we can return whatever
    }

    public SymbolicExpression visit(Division a) {
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        return null; // We never read the result, so we can return whatever
    }

    public SymbolicExpression visit(Sin a) {
        a.getLhs().accept(this);
        return null; // We never read the result, so we can return whatever
    }

    public SymbolicExpression visit(Cos a) {
        a.getLhs().accept(this);
        return null; // We never read the result, so we can return whatever
    }

    public SymbolicExpression visit(Log a) {
        a.getLhs().accept(this);
        return null; // We never read the result, so we can return whatever
    }

    public SymbolicExpression visit(Exp a) {
        a.getLhs().accept(this);
        return null; // We never read the result, so we can return whatever
    }

    public SymbolicExpression visit(Negation a) {
        a.getLhs().accept(this);
        return null; // We never read the result, so we can return whatever
    }

    public SymbolicExpression visit(Constant a) {
        return null; // We never read the result, so we can return whatever
    }

    public SymbolicExpression visit(Variable a) {
        return null; // We never read the result, so we can return whatever
    }

    public SymbolicExpression visit(Quit a) {
        a.accept(this);
        return null; // We never read the result, so we can return whatever
    }

    public SymbolicExpression visit(Vars a) {
        a.accept(this);
        return null; // We never read the result, so we can return whatever
    }

    public SymbolicExpression visit(Clear a) {
        a.accept(this);
        return null; // We never read the result, so we can return whatever
    }

    public SymbolicExpression visit(End a) {
        a.accept(this);
        return null; // We never read the result, so we can return whatever
    }

    public SymbolicExpression visit(Scope a) {
        // a.accept(this);
        a.getExpression().accept(this);
        return null; // We never read the result, so we can return whatever
    }

    public SymbolicExpression visit(Conditional a) {
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        return null;
    }

    @Override
    public SymbolicExpression visit(Sequence n) {
        for (SymbolicExpression expression : n.getExpressions()) {
            expression.accept(this);
        }

        return null;
    }

    @Override
    public SymbolicExpression visit(FunctionDeclaration n) {

        for (Variable parameter : n.getParameters()) {
            if (Constants.namedConstants.containsKey(parameter.getName())) {
                throw new RuntimeException("Cannot use named constant as parameter");
            }
        }

        n.getSequence().accept(this);

        return null;
    }

    @Override
    public SymbolicExpression visit(FunctionCall n) {
        for (SymbolicExpression argument : n.getArguments()) {
            argument.accept(this);
        }

        return null;
    }

}