package org.ioopm.calculator.ast;

public abstract class BasicVisitor implements Visitor {

    // Binary 

    @Override
    public SymbolicExpression visit(Addition n) {
        n.getLhs().accept(this);
        n.getRhs().accept(this);
        return null;
    }

    @Override
    public SymbolicExpression visit(Subtraction n) {
        n.getLhs().accept(this);
        n.getRhs().accept(this);
        return null;
    }

    @Override
    public SymbolicExpression visit(Multiplication n) {
        n.getLhs().accept(this);
        n.getRhs().accept(this);
        return null;
    }

    @Override
    public SymbolicExpression visit(Division n) {
        n.getLhs().accept(this);
        n.getRhs().accept(this);
        return null;
    }

    @Override
    public SymbolicExpression visit(Assignment n) {
        n.getLhs().accept(this);
        n.getRhs().accept(this);
        return null;
    }

    // Unary 

    @Override
    public SymbolicExpression visit(Sin n) {
        n.getLhs().accept(this);
        return null;
    }

    @Override
    public SymbolicExpression visit(Cos n) {
        n.getLhs().accept(this);
        return null;
    }

    @Override
    public SymbolicExpression visit(Exp n) {
        n.getLhs().accept(this);
        return null;
    }

    @Override
    public SymbolicExpression visit(Log n) {
        n.getLhs().accept(this);
        return null;
    }

    @Override
    public SymbolicExpression visit(Negation n) {
        n.getLhs().accept(this);
        return null;
    }

    // Atom

    @Override
    public SymbolicExpression visit(Constant n) {
        return null;
    }

    @Override
    public SymbolicExpression visit(Variable n) {
        return null;
    }

    // @Override
    // public SymbolicExpression visit(NamedConstant n) {
    //     return null;
    // }

    // Commands

    @Override
    public SymbolicExpression visit(Quit n) {
        return null;
    }

    @Override
    public SymbolicExpression visit(Vars n) {
        return null;
    }

    @Override
    public SymbolicExpression visit(Clear n) {
        return null;
    }

    @Override
    public SymbolicExpression visit(End n) {
        return null;
    }

    // Scope

    @Override
    public SymbolicExpression visit(Scope n) {
        n.getExpression().accept(this);
        return null;
    }

    // Conditional

    @Override
    public SymbolicExpression visit(Conditional n) {
        n.getLhs().accept(this);
        n.getRhs().accept(this);
        n.getIf().accept(this);
        n.getElse().accept(this);
        return null;
    }

    // Sequence

    @Override
    public SymbolicExpression visit(Sequence n) {
        for (SymbolicExpression expression : n.getExpressions()) {
            expression.accept(this);
        }
        return null;
    }

    // FunctionDeclaration

    @Override
    public SymbolicExpression visit(FunctionDeclaration n) {
        n.getSequence().accept(this);
        return null;
    }

    // FunctionCall

    @Override
    public SymbolicExpression visit(FunctionCall n) {
        for (SymbolicExpression argument : n.getArguments()) {
            argument.accept(this);
        }
        return null;
    }
}