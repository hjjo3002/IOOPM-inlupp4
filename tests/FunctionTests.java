import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.*;

import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FunctionTests {
    Environment env;
    CalculatorParser parser;
    EvaluationVisitor evaluator;

    @BeforeEach
    void init() {
        env = new Environment();
        parser = new CalculatorParser();
        evaluator = new EvaluationVisitor();
    }

    private void declare(String declaration, String... body)
            throws Exception {

        FunctionDeclaration function = (FunctionDeclaration) parser.parse(declaration, env);

        for (String line : body) {
            function.getSequence().addToSequence(
                    parser.parse(line, env));
        }

        env.addFunction(function);
    }

    private SymbolicExpression evaluate(String input)
            throws Exception {

        return evaluator.evaluate(parser.parse(input, env), env);
    }

    @Test
    void testFunction() throws Exception {
        declare("function sum(x,y)", "x + y");

        assertEquals(new Constant(7), evaluate("sum(3,4)"));
        assertEquals(new Constant(10), evaluate("sum(5,5)"));
    }

    @Test
    void testNoParameters() throws Exception {
        declare("function foo()", "42");

        assertEquals(new Constant(42), evaluate("foo()"));
    }

    @Test
    void testSequence() throws Exception {
        declare("function foo(x,y)",
                "x + y = z",
                "z * 2");

        assertEquals(new Constant(14), evaluate("foo(3,4)"));
    }

    @Test
    void testVariableArguments() throws Exception {
        declare("function sum(x,y)", "x + y");

        evaluate("5 = a");
        evaluate("10 = b");

        assertEquals(new Constant(15), evaluate("sum(a,b)"));
    }

    @Test
    void testFactorial() throws Exception {
        declare("function fac(n)",
                "n - 1 = m",
                "if n > 1 {fac(m) * n} else {1}");

        assertEquals(new Constant(1), evaluate("fac(1)"));
        assertEquals(new Constant(6), evaluate("fac(3)"));
        assertEquals(new Constant(120), evaluate("fac(5)"));

        assertFalse(env.containsKey(new Variable("n")));
        assertFalse(env.containsKey(new Variable("m")));
    }

    @Test
    void testGCD() throws Exception {
        declare("function gcd(a,b)",
                "b - a = ba",
                "a - b = ab",
                "if a == b {a} else {if a < b {gcd(a,ba)} else {gcd(ab,b)}}");

        assertEquals(new Constant(6), evaluate("gcd(12,18)"));
        assertEquals(new Constant(5), evaluate("gcd(5,5)"));
        assertEquals(new Constant(1), evaluate("gcd(7,3)"));
    }

}