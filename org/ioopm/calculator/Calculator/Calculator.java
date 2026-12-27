package org.ioopm.calculator.Calculator;

import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.*;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Environment environment = new Environment();

        // final Constants constants = new Constants();
        final CalculatorParser parser = new CalculatorParser();
        Boolean loop = true;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to our Calculator!");

        boolean functionMode = false;
        FunctionDeclaration currentFunction = null;
        FunctionCallChecker functionCallChecker = new FunctionCallChecker();
        FunctionDeclarationChecker functionDeclarationChecker = new FunctionDeclarationChecker();

        while (loop) {

            String input = scanner.nextLine();
            try {
                SymbolicExpression expression = parser.parse(input, environment);

                if (expression instanceof FunctionDeclaration) {
                    if (functionMode) {
                        throw new NestedFunctionException("Functions cant be nested");
                    }
                    currentFunction = (FunctionDeclaration) expression;
                    functionMode = true;
                    continue;
                }

                if (expression instanceof End) {
                    if (!functionMode) {
                        throw new FunctionSyntaxException("unexpected end");
                    }
                    if (functionDeclarationChecker.check(currentFunction)) {
                        environment.addFunction(currentFunction);
                    }
                    functionMode = false;
                    currentFunction = null;
                    continue;
                }
                if (functionMode) {
                    currentFunction.getSequence().addToSequence(expression);
                    continue;
                }
                if (!functionCallChecker.check(expression, environment)) {
                    continue;
                }

                if (expression.isCommand()) {
                    if (expression == Quit.instance()) {
                        loop = false;
                    }
                    if (expression == Vars.instance()) {
                        System.out.println(environment);

                    }
                    if (expression == Clear.instance()) {
                        environment = new Environment();
                        System.out.println(environment);
                    }
                } else {
                    final NamedConstantChecker namedConstantCheckerchecker = new NamedConstantChecker();
                    final EvaluationVisitor evaluator = new EvaluationVisitor();
                    final ReassignmentChecker reassignmentChecker = new ReassignmentChecker();

                    if (namedConstantCheckerchecker.check(expression)
                            && reassignmentChecker.check(expression)) {
                        final SymbolicExpression evaluationResult = evaluator.evaluate(expression, environment);
                        System.out.println(evaluationResult);
                    }
                }

            } catch (Exception e) {
                System.out.println(e);
                System.out.println("try again");
            }

        }
        scanner.close();
    }
}
