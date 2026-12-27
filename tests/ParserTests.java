
import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.*;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class ParserTests {
    Environment env = new Environment();
    CalculatorParser parser = new CalculatorParser();

    SymbolicExpression Const1 = new Constant(2);
    SymbolicExpression Vari1 = new Variable("x");

    SymbolicExpression Sin1 = new Sin(Const1);
    SymbolicExpression Cos1 = new Cos(Vari1);
    SymbolicExpression Log1 = new Log(Const1);
    SymbolicExpression Exp1 = new Exp(Const1);
    SymbolicExpression Neg1 = new Negation(Vari1);

    SymbolicExpression Add1 = new Addition(Const1, Vari1);
    SymbolicExpression Sub1 = new Subtraction(Const1, Vari1);
    SymbolicExpression Mult1 = new Multiplication(Const1, Vari1);
    SymbolicExpression Div1 = new Division(Const1, Vari1);
    SymbolicExpression Ass1 = new Assignment(Const1, Vari1);

    SymbolicExpression MultAdd1 = new Multiplication(Const1, Add1);

    @BeforeAll
    static void initAll() {
    }

    @BeforeEach
    void init() {
        env = new Environment();
        parser = new CalculatorParser();
    }

    @Disabled
    @AfterAll
    static void afterAll() {

    }

    @AfterEach
    void afterEach() {

    }

    // Constant and VaSubble

    @Test
    void parseConstant() throws Exception {
        String value = Const1.toString();
        SymbolicExpression result = parser.parse(value, env);

        assertEquals(Const1, result);
    }

    @Test
    void parseVarible() throws Exception {
        String value = Vari1.toString();
        SymbolicExpression result = parser.parse(value, env);

        assertEquals(Vari1, result);
    }

    // Unary

    @Test
    void parseSin() throws Exception {
        String value = Sin1.toString();
        SymbolicExpression result = parser.parse(value, env);

        assertEquals(Sin1, result);
    }

    @Test
    void parseCos() throws Exception {
        String value = Cos1.toString();
        SymbolicExpression result = parser.parse(value, env);

        assertEquals(Cos1, result);
    }

    @Test
    void parseLog() throws Exception {
        String value = Log1.toString();
        SymbolicExpression result = parser.parse(value, env);

        assertEquals(Log1, result);
    }

    @Test
    void parseExp() throws Exception {
        String value = Exp1.toString();
        SymbolicExpression result = parser.parse(value, env);

        assertEquals(Exp1, result);
    }

    @Test
    void parseNeg() throws Exception {
        String value = Neg1.toString();
        SymbolicExpression result = parser.parse(value, env);

        assertEquals(Neg1, result);
    }

    // Binary
    @Test
    void parseAddition() throws Exception {
        String value = Add1.toString();
        SymbolicExpression result = parser.parse(value, env);

        assertEquals(Add1, result);
    }

    @Test
    void parseSubtraction() throws Exception {
        String value = Sub1.toString();
        SymbolicExpression result = parser.parse(value, env);

        assertEquals(Sub1, result);
    }

    @Test
    void parseMultiplication() throws Exception {
        String value = Mult1.toString();
        SymbolicExpression result = parser.parse(value, env);

        assertEquals(Mult1, result);
    }

    @Test
    void parseDivision() throws Exception {
        String value = Div1.toString();
        SymbolicExpression result = parser.parse(value, env);

        assertEquals(Div1, result);
    }

    @Test
    void parseAssignment() throws Exception {
        String value = Ass1.toString();
        SymbolicExpression result = parser.parse(value, env);

        assertEquals(Ass1, result);
    }

    @Test
    void parseMultAndAdd() throws Exception {
        String value = MultAdd1.toString();
        SymbolicExpression result = parser.parse(value, env);

        assertEquals(MultAdd1, result);
    }

    @Test
    void parseDubbleNegation() throws Exception {
        SymbolicExpression dubNeg = new Negation(new Negation(Vari1));
        String value = dubNeg.toString();
        SymbolicExpression result = parser.parse(value, env);

        assertEquals(dubNeg, result);
    }

    @Test
    void longExpression() throws Exception {
        SymbolicExpression Long = new Assignment(new Division(Add1, new Division(new Sin(Vari1), MultAdd1)), Vari1);
        String value = Long.toString();

        SymbolicExpression result = parser.parse(value, env);
        System.out.print(result);

        assertEquals(Long, result);
    }

    @Test
    public void testFunctionCall() throws IOException {
        SymbolicExpression result = parser.parse("sum(3,4)", env);

        assertTrue(result instanceof FunctionCall);

        FunctionCall call = (FunctionCall) result;

        assertEquals("sum", call.getName());
        assertEquals(2, call.getArguments().size());
        assertEquals(new Constant(3), call.getArguments().get(0));
        assertEquals(new Constant(4), call.getArguments().get(1));
    }

    void parseScope() throws Exception {
        assertEquals(new Scope(new Addition(Const1, Vari1)), parser.parse("{2 + x}", env));
    }

    @Test
    void parseConditional() throws Exception {
        SymbolicExpression result = parser.parse("if x > y {1} else {0}", env);

        assertTrue(result instanceof Conditional);

        Conditional conditional = (Conditional) result;

        assertEquals(new Variable("x"), conditional.getLhs());
        assertEquals(new Variable("y"), conditional.getRhs());
        assertEquals(">", conditional.getOperator());
        assertEquals(new Scope(new Constant(1)), conditional.getIf());
        assertEquals(new Scope(new Constant(0)), conditional.getElse());
    }

    @Test
    void parseConditionalConstants() throws Exception {
        Conditional result = (Conditional) parser.parse(
                "if 5 > 3 {1} else {0}", env);

        assertEquals(new Constant(5), result.getLhs());
        assertEquals(new Constant(3), result.getRhs());
    }
}
