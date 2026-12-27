import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.*;

import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CheckerTests {
    Environment env = new Environment();
    CalculatorParser parser = new CalculatorParser();

    @BeforeEach
    void init() {
        env = new Environment();
        parser = new CalculatorParser();
    }

    @Test
    public void testFunctionCallChecker() throws Exception {
        Environment env = new Environment();
        CalculatorParser parser = new CalculatorParser();
        FunctionCallChecker fcc = new FunctionCallChecker();

        FunctionDeclaration function = (FunctionDeclaration) parser.parse("function sum(x,y)", env);

        env.addFunction(function);

        assertTrue(fcc.check(parser.parse("sum(3,4)", env), env));

        assertFalse(fcc.check(parser.parse("sum(3)", env), env));

        assertFalse(fcc.check(parser.parse("sum(3,4,5)", env), env));

        assertFalse(fcc.check(parser.parse("unknown(3)", env), env));

        assertFalse(fcc.check(parser.parse("5 + sum(3)", env), env));
    }

    @Test
    public void testFunctionDeclarationChecker() throws Exception {

        Environment env = new Environment();
        CalculatorParser parser = new CalculatorParser();
        FunctionDeclarationChecker fdc = new FunctionDeclarationChecker();

        FunctionDeclaration valid = (FunctionDeclaration) parser.parse("function max(x,y)", env);

        valid.getSequence().addToSequence(parser.parse("if x > y { x } else { y }", env));

        assertTrue(fdc.check(valid));

        FunctionDeclaration invalid = (FunctionDeclaration) parser.parse("function max(x,y)", env);

        invalid.getSequence().addToSequence(parser.parse("if z > y { z } else { y }", env));

        assertFalse(fdc.check(invalid));
    }

    @Test
    public void testEnd() throws Exception {
        assertTrue(parser.parse("end", env) instanceof End);
    }

}