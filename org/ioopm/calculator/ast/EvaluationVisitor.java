package org.ioopm.calculator.ast;
import java.util.*;


public class EvaluationVisitor implements Visitor {
    private EnvironmentStack env = null;

    public SymbolicExpression evaluate(SymbolicExpression topLevel, Environment env) {
        this.env = new EnvironmentStack(env);
        return topLevel.accept(this);
    }

    // This method gets called from Addition.accept(Visitor v) -- you should
    // be able to see from the eval() methods how these should behave (i.e.,
    // compare this method with your Addition::eval() and Symbolic.addition)
    public SymbolicExpression visit(Addition n) {
        // Visit the left hand side and right hand side subexpressions
        SymbolicExpression left = n.getLhs().accept(this);
        SymbolicExpression right = n.getRhs().accept(this);
        // When we come back here, the visitor has visited all subexpressions,
        // meaning left and right point to newly created trees reduced to
        // the extent possible (best case -- both are constants)

        // If subexpressions are fully evaluated, replace them in
        // the tree with a constant whose value is the sub of the
        // subexpressions, if not, simply construct a new addition
        // node from the new subexpressions
        if (left.isConstant() && right.isConstant()) {
            return new Constant(left.getValue() + right.getValue());
        } else {
            return new Addition(left, right);
        }
    }

    public SymbolicExpression visit(Subtraction n) {
        // Visit the left hand side and right hand side subexpressions
        SymbolicExpression left = n.getLhs().accept(this);
        SymbolicExpression right = n.getRhs().accept(this);

        if (left.isConstant() && right.isConstant()) {
            return new Constant(left.getValue() - right.getValue());
        } else {
            return new Subtraction(left, right);
        }
    }

    public SymbolicExpression visit(Multiplication n) {
        // Visit the left hand side and right hand side subexpressions
        SymbolicExpression lhs = n.getLhs().accept(this);
        SymbolicExpression rhs = n.getRhs().accept(this);

        if (lhs.isConstant() && rhs.isConstant()) {
            return new Constant(lhs.getValue() * rhs.getValue());
        } else {
            return new Multiplication(lhs, rhs);
        }
    }

    public SymbolicExpression visit(Division n) {
        SymbolicExpression lhs = n.getLhs().accept(this);
        SymbolicExpression rhs = n.getRhs().accept(this);

        if (lhs.isConstant() && rhs.isConstant()) {
            if (rhs.getValue() == 0) {
                throw new RuntimeException("Division with 0");
            }
            return new Constant(lhs.getValue() / rhs.getValue());
        }
        return new Division(lhs, rhs);
    }

    public SymbolicExpression visit(Assignment n) {
        SymbolicExpression lhs = n.getLhs().accept(this);
        SymbolicExpression rhs = n.getRhs();

        if (rhs.isNamedConstant()) {
            throw new IllegalAssignmentException("Error: Cannot be a named Constant");
        }

        if (rhs.isVariable()) {
            Variable rhsVariable = (Variable) rhs;
            env.put(rhsVariable, lhs);

            return lhs;
        }
        throw new RuntimeException("Error: Must be variable on right hand side!");
    }

    public SymbolicExpression visit(Variable n) {
        String a = this.toString();

        if (Constants.namedConstants.containsKey(this.toString())) {

            double res = Constants.namedConstants.get(this.toString());
            SymbolicExpression resRym = new NamedConstant(a, res);
            System.out.println(resRym);
            return resRym;
        }

        if (env.containsKey(n)) {
            SymbolicExpression value = env.get(n);
            return value;
        }
        return n;
    }

    public SymbolicExpression visit(Constant n) {
        return n;
    }

    public SymbolicExpression visit(Sin n) {
        SymbolicExpression lhs = n.getLhs().accept(this);

        if (lhs.isConstant()) {
            return new Constant(Math.sin(lhs.getValue()));
        } else {
            return new Sin(lhs);
        }
    }

    public SymbolicExpression visit(Cos n) {
        SymbolicExpression lhs = n.getLhs().accept(this);

        if (lhs.isConstant()) {
            return new Constant(Math.cos(lhs.getValue()));
        } else {
            return new Cos(lhs);
        }
    }

    public SymbolicExpression visit(Log n) {
        SymbolicExpression lhs = n.getLhs().accept(this);
        if (lhs.isConstant()) {
            return new Constant(Math.log(lhs.getValue()));
        } else {
            return new Log(lhs);
        }
    }

    public SymbolicExpression visit(Exp n) {
        SymbolicExpression lhs = n.getLhs().accept(this);
        if (lhs.isConstant()) {
            return new Constant(Math.exp(lhs.getValue()));
        } else {
            return new Exp(lhs);
        }

    }

    public SymbolicExpression visit(Negation n) {
        SymbolicExpression lhs = n.getLhs().accept(this);

        if (lhs.isConstant()) {
            return new Constant(-lhs.getValue());
        } else {
            return new Negation(lhs); // new constant???
        }
    }

    public SymbolicExpression visit(Quit n) {
        throw new RuntimeException("Cant evaluate a command");
    }

    public SymbolicExpression visit(Vars n) {
        throw new RuntimeException("Cant evaluate a command");
    }

    public SymbolicExpression visit(Clear n) {
        throw new RuntimeException("Cant evaluate a command");
    }

    public SymbolicExpression visit(End n) {
        throw new RuntimeException("Cant evaluate a command");
    }

    public SymbolicExpression visit(Scope n) {
        env.pushEnvironment();

        try {
            return n.getExpression().accept(this);
        } finally {
            env.popEnvironment();
        }

    }

    public SymbolicExpression visit(Conditional n) {
        SymbolicExpression rhs = n.getRhs().accept(this);
        SymbolicExpression lhs = n.getLhs().accept(this);

        if (!lhs.isConstant() || !rhs.isConstant()) {
            // kasta exception
            throw new IllegalConditionException("Both sides must be constants");
        }

        String operator = n.getOperator();

        if (operator.equals("==")) {
            if (lhs.getValue() == rhs.getValue()) {
                return n.getIf().accept(this);
            } else {
                return n.getElse().accept(this);
            }
        }
        if (operator.equals("<=")) {
            if (lhs.getValue() <= rhs.getValue()) {
                return n.getIf().accept(this);
            } else {
                return n.getElse().accept(this);
            }

        }
        if (operator.equals("<")) {
            if (lhs.getValue() < rhs.getValue()) {
                return n.getIf().accept(this);
            } else {
                return n.getElse().accept(this);
            }

        }
        if (operator.equals(">=")) {
            if (lhs.getValue() >= rhs.getValue()) {
                return n.getIf().accept(this);
            } else {
                return n.getElse().accept(this);
            }

        }
        if (operator.equals(">")) {
            if (lhs.getValue() > rhs.getValue()) {
                return n.getIf().accept(this);
            } else {
                return n.getElse().accept(this);
            }

        } else {
        } // ?

        throw new IllegalConditionException("Unknown operator: " + operator);
    }

    public SymbolicExpression visit(Sequence n) {
        SymbolicExpression result = null;

        for (SymbolicExpression expression : n.getExpressions()) {
            result = expression.accept(this);
        }

        return result;
    }

    public SymbolicExpression visit(FunctionDeclaration n) {
        return n;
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

        ArrayList<SymbolicExpression> values = new ArrayList<>();

        for (SymbolicExpression argument : n.getArguments()) {
            values.add(argument.accept(this));
        }

        env.pushEnvironment();

        try {
            for (int i = 0; i < values.size(); i++) {
                Variable parameter = function.getParameters().get(i);
                env.put(parameter, values.get(i));
            }

            return function.getSequence().accept(this);

        } finally {
            env.popEnvironment();
        }
    }
}
