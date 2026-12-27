package org.ioopm.calculator.ast;

import java.util.HashMap;

public class ReassignmentChecker implements Visitor {
    HashMap<Variable, Boolean> hashmap = new HashMap<>();

    public boolean check(SymbolicExpression symbolicExpression) {
        hashmap.clear();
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

        if (a.getRhs().isVariable()) {
            Variable v = (Variable) a.getRhs();

            if (hashmap.containsKey(v)) {
                throw new RuntimeException(" Cant assign multiple " + a.getRhs().getName() + " times");
            } else {
                hashmap.put(v, true);
            }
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
        return null; // We never read the result, so we can return whatever
    }

    public SymbolicExpression visit(Conditional a) {
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        return null;
    }

    public SymbolicExpression visit(Sequence a) {
        return null; // We never read the result, so we can return whatever
    }

    public SymbolicExpression visit(FunctionDeclaration a) {
        return null; // We never read the result, so we can return whatever
    }

    @Override
    public SymbolicExpression visit(FunctionCall n) {
        for (SymbolicExpression argument : n.getArguments()) {
            argument.accept(this);
        }

        return null;
    }

}