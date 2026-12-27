
import static org.junit.jupiter.api.Assertions.*;
import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.CalculatorParser;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class AstTests {
    Environment env = new Environment();
    NamedConstantChecker namedConstantCheckerchecker = new NamedConstantChecker();
    EvaluationVisitor evaluator = new EvaluationVisitor();
    ReassignmentChecker reassignmentChecker = new ReassignmentChecker();

    SymbolicExpression sb1 = new Addition(new Constant(5), new Constant(37));
    SymbolicExpression sb1copy = new Addition(new Constant(5), new Constant(37));
    SymbolicExpression sb1falsecopy = new Addition(new Constant(6), new Constant(37));

    SymbolicExpression sb2 = new Subtraction(new Constant(5), new Constant(37));
    SymbolicExpression sb3 = new Division(new Variable("x"), new Constant(37));
    SymbolicExpression sb4 = new Multiplication(new Constant(5), new Constant(37));

    SymbolicExpression sb5 = new Sin(new Constant(5));
    SymbolicExpression sb5copy = new Sin(new Constant(5));
    SymbolicExpression sb5falsecopy = new Sin(new Constant(6));

    SymbolicExpression sb6 = new Cos(new Constant(Math.PI));
    SymbolicExpression sb7 = new Exp(new Variable("x"));
    SymbolicExpression sb8 = new Log(new Constant(1));
    SymbolicExpression sb9 = new Negation(new Constant(1));

    SymbolicExpression sb10 = new Variable("y");
    SymbolicExpression sb10copy = new Variable("y");
    SymbolicExpression sb10falsecopy = new Variable("yy");

    SymbolicExpression sb11 = new Constant(10);
    SymbolicExpression sb12 = new Constant(0);
    SymbolicExpression sb13 = new Constant(-0);

    SymbolicExpression sb14 = new Assignment(new Constant(4), new Variable("z"));

    SymbolicExpression sb15 = new Constant(4);
    SymbolicExpression sb16 = new Cos(new Constant(0));

    SymbolicExpression sb17 = Quit.instance();
    SymbolicExpression sb18 = Vars.instance();
    SymbolicExpression sb19 = Clear.instance();

    SymbolicExpression sbE = new NamedConstant("e", Math.E);
    SymbolicExpression sbPi = new NamedConstant("pi", Math.PI);

    @BeforeAll
    static void initAll() {
    }

    @BeforeEach
    void init() {
        env = new Environment();
        namedConstantCheckerchecker = new NamedConstantChecker();
        evaluator = new EvaluationVisitor();
        reassignmentChecker = new ReassignmentChecker();

    }

    @Disabled
    @AfterAll
    static void afterAll() {

    }

    @AfterEach
    void afterEach() {

    }

    // getName tests:
    @Test
    void getNameAddition() {
        assertEquals("+", sb1.getName());
    }

    @Test
    void getNameSubtraction() {
        // System.out.println(sb1.getName());
        assertEquals("-", sb2.getName());
    }

    @Test
    void getNameMultiplication() {
        assertEquals("*", sb4.getName());
    }

    @Test
    void getNameDivision() {
        assertEquals("/", sb3.getName());
    }

    @Test
    void getNameFalse() {
        assertNotEquals("/", sb1.getName());
        assertNotEquals("*", sb1.getName());
        assertNotEquals("-", sb1.getName());
    }

    @Test
    void getNameSin() {
        assertEquals("Sin", sb5.getName());
    }

    @Test
    void getNameCos() {
        assertEquals("Cos", sb6.getName());
    }

    @Test
    void getNameExp() {
        assertEquals("Exp", sb7.getName());
    }

    @Test
    void getNameLog() {
        assertEquals("Log", sb8.getName());
    }

    @Test
    void getNameNegation() {
        assertEquals("-", sb9.getName());
    }

    @Test
    void getNameCommands() {
        assertEquals("Quit", Quit.instance().getName());
        assertEquals("Vars", Vars.instance().getName());
        assertEquals("Clear", Clear.instance().getName());
    }

    // isConstant
    @Test
    void isConstantFalse() {
        assertFalse(sb1.isConstant());
        assertFalse(sb3.isConstant());
        assertFalse(sb4.isConstant());
        assertFalse(sb9.isConstant());
    }

    @Test
    void isConstantCommand() {
        assertFalse(Quit.instance().isConstant());
    }

    @Test
    void isConstantTrue() {
        assertFalse(sb10.isConstant());
        assertTrue(sb11.isConstant());
        assertTrue(sb12.isConstant());
        assertTrue(sb13.isConstant());
    }

    // prioity
    @Test
    void getPrioBinary() {
        assertEquals(50, sb1.getPriority());
        assertEquals(50, sb2.getPriority());
        assertEquals(100, sb3.getPriority());
        assertEquals(100, sb4.getPriority());
    }

    @Test
    void getPrioUnary() {
        assertEquals(100, sb5.getPriority());
        assertEquals(100, sb6.getPriority());
        assertEquals(100, sb7.getPriority());
        assertEquals(100, sb8.getPriority());
    }

    @Test
    void getPrioAssignment() {
        assertEquals(10, sb14.getPriority());
    }

    // getValue
    @Test
    void getValueConstant() {
        assertEquals(4.0, sb15.getValue());
    }

    @Test
    void getValueWithEval() {
        SymbolicExpression sb16Eval = evaluator.evaluate(sb16, env);
        assertEquals(1.0, sb16Eval.getValue());
    }

    // isCommand
    @Test
    void isCommand() {
        assertFalse(sb1.isCommand());
        assertTrue(sb17.isCommand());
        assertTrue(sb18.isCommand());
        assertTrue(sb19.isCommand());
    }

    @Test
    void isQuit() {
        assertTrue(sb17.isQuit());
        assertFalse(sb17.isVars());
        assertFalse(sb17.isClear());
    }

    @Test
    void isVars() {
        assertFalse(sb18.isQuit());
        assertTrue(sb18.isVars());
        assertFalse(sb18.isClear());

    }

    @Test
    void isClear() {
        assertFalse(sb19.isQuit());
        assertFalse(sb19.isVars());
        assertTrue(sb19.isClear());
    }

    // equals
    @Test
    void equalsBinary() {
        assertTrue(sb1.equals(sb1copy));
        assertFalse(sb1.equals(sb1falsecopy));
    }

    @Test
    void equalsUnary() {
        assertTrue(sb5.equals(sb5copy));
        assertFalse(sb5.equals(sb5falsecopy));

    }

    @Test
    void equalsVariable() {
        assertTrue(sb10.equals(sb10copy));
        assertFalse(sb10.equals(sb10falsecopy));
    }

    @Test
    void equalsConstant() {
        assertEquals(new Constant(5), new Constant(5));
        assertNotEquals(new Constant(5), new Constant(6));
    }

    @Test
    void equalsDifferentTypes() {
        assertNotEquals(sb1, sb2);
        assertNotEquals(sb1, sb4);

        assertNotEquals(new Sin(new Constant(5)), new Cos(new Constant(5)));

        assertNotEquals(new Constant(5), new Variable("x"));
        assertNotEquals(sb1, null);
        assertNotEquals(sb1, "hej");
    }

    @Test
    void equalsBinaryOrder() {
        SymbolicExpression A = new Subtraction(new Constant(5), new Constant(37));
        SymbolicExpression B = new Subtraction(new Constant(37), new Constant(5));

        assertNotEquals(A, B);
    }

    // toString

    @Test
    void binaryToString() {
        assertEquals("5.0 + 37.0", sb1.toString());
        assertEquals("5.0 - 37.0", sb2.toString());
        assertEquals("x / 37.0", sb3.toString());
        assertEquals("5.0 * 37.0", sb4.toString());
    }

    @Test
    void unaryToString() {
        assertEquals("Sin 5.0", sb5.toString());
        assertEquals("Cos 3.141592653589793", sb6.toString());
        assertEquals("Exp x", sb7.toString());
        assertEquals("Log 1.0", sb8.toString());
        assertEquals("- 1.0", sb9.toString());
    }

    @Test
    void atomToString() {
        assertEquals("y", sb10.toString());
        assertEquals("5.0", new Constant(5).toString());
    }

    @Test
    void testParenthesesToString() {
        assertEquals("(5.0 + 37.0) * 2.0", new Multiplication(sb1, new Constant(2)).toString());
        assertEquals("Sin (5.0 + 37.0)", new Sin(sb1).toString());
        assertEquals("5.0 + 5.0 * 37.0", new Addition(new Constant(5), sb4).toString());
    }

    // eval
    @Test
    void getValueEval() {
        SymbolicExpression sb16Eval = evaluator.evaluate(sb16, env);
        assertEquals(1.0, sb16Eval.getValue());
    }

    @Test
    void evalBinary() {
        assertEquals(new Constant(42.0), evaluator.evaluate(sb1, env));
        assertEquals(new Constant(-32), evaluator.evaluate(sb2, env));
        assertEquals(new Division(new Variable("x"), new Constant(37)), evaluator.evaluate(sb3, env));
        assertEquals(new Constant(185.0), evaluator.evaluate(sb4, env));
        assertEquals(new Constant(5), evaluator.evaluate(new Division(new Constant(10), new Constant(2)), env));
    }

    @Test
    void evalUnary() {
        assertEquals(new Constant(-1), evaluator.evaluate(sb9, env));
        assertEquals(new Constant(0), evaluator.evaluate(sb8, env));
        assertEquals(new Constant(-1), evaluator.evaluate(sb6, env));

        assertEquals(1.0, evaluator.evaluate(new Sin(new Constant(Math.PI / 2)), env).getValue());
        assertEquals(Math.E, evaluator.evaluate(new Exp(new Constant(1)), env).getValue());
        assertEquals(-1.0, evaluator.evaluate(new Cos(new Constant(Math.PI)), env).getValue());
    }

    @Test
    void evalVarible() {
        SymbolicExpression A = new Assignment(new Constant(1), new Variable("z"));
        SymbolicExpression B = new Assignment(new Multiplication(new Constant(2), sb3), new Variable("z"));

        assertEquals("1.0", evaluator.evaluate(A, env).toString());
        assertEquals("2.0 * (x / 37.0)", evaluator.evaluate(B, env).toString());

        assertEquals(new Sin(new Variable("x")), evaluator.evaluate(new Sin(new Variable("x")), env));
    }

    @Test
    void evalAssignment() {
        evaluator.evaluate(sb14, env);

        assertEquals(new Constant(4), env.get(new Variable("z")));
        assertEquals(new Constant(4), evaluator.evaluate(new Variable("z"), env));
    }

    // namedConstant tests
    @Test
    void isNamedConstant() {
        assertTrue(sbE.isNamedConstant());
        assertTrue(sbPi.isNamedConstant());
    }

    @Test
    void validNamedConstantChecker() {
        SymbolicExpression legaSymbolicExpression = new Addition(new Constant(1), sbE);
        assertTrue(namedConstantCheckerchecker.check(legaSymbolicExpression));
        assertEquals(new Constant(1 + Math.E), evaluator.evaluate(legaSymbolicExpression, env));
    }

    @Test
    void invalidNamedConstantChecker() {
        SymbolicExpression illegaSymbolicExpression = new Assignment(new Constant(1), sbE);
        assertFalse(namedConstantCheckerchecker.check(illegaSymbolicExpression));
        assertThrows(RuntimeException.class, () -> evaluator.evaluate(illegaSymbolicExpression, env));
    }

    @Test
    void nestedNamedConstantChecker() {
        SymbolicExpression A = new Assignment(new Constant(5), sbPi);

        assertFalse(namedConstantCheckerchecker.check(new Addition(A, new Constant(2))));

        assertFalse(namedConstantCheckerchecker.check(new Sin(A)));
    }

    // Reassignment tests
    @Test
    void validReassignmentChecker() {
        SymbolicExpression sb = new Assignment(new Constant(1), new Variable("x"));
        SymbolicExpression legaSymbolicExpression = new Addition(sb14, sb);
        assertTrue(reassignmentChecker.check(legaSymbolicExpression));
    }

    @Test
    void testReassignmentChecker() {
        SymbolicExpression A = new Assignment(new Constant(5), new Variable("x"));
        SymbolicExpression C = new Assignment(new Constant(3), new Variable("x"));

        assertFalse(reassignmentChecker.check(new Addition(A, C)));
        assertFalse(reassignmentChecker.check(new Addition(A, A)));
    }

    // sort varibles test
    @Test
    void testEnvironmentToString() {
        env.put(new Variable("z"), new Constant(5));
        env.put(new Variable("a"), new Constant(2));
        env.put(new Variable("x"), new Constant(3));

        assertEquals("Variables: a = 2.0, x = 3.0, z = 5.0, ", env.toString());
    }

    @Test
    void correctVaribleUse() {
        SymbolicExpression sb = new Addition(sb14, sb1);
        assertTrue(namedConstantCheckerchecker.check(sb));
        assertTrue(reassignmentChecker.check(sb));
    }

    @Test
    void evalNestedExpression() {
        SymbolicExpression A = new Multiplication(new Addition(new Constant(5),
                new Constant(3)), new Constant(2));

        assertEquals(new Constant(16), evaluator.evaluate(A, env));
    }

    // Conditional tests
    @Test
    void testConditionalEvaluation() {
        Environment env = new Environment();
        EvaluationVisitor evaluator = new EvaluationVisitor();

        Variable x = new Variable("x");
        Variable y = new Variable("y");

        env.put(x, new Constant(3));
        env.put(y, new Constant(4));

        Scope ifBranch = new Scope(new Constant(42));
        Scope elseBranch = new Scope(new Constant(10));

        String[] operators = { "<", ">", "<=", ">=", "==" };
        double[] expected = { 42, 10, 42, 10, 10 };

        for (int i = 0; i < operators.length; i++) {
            Conditional c = new Conditional(
                    x, y, operators[i], ifBranch, elseBranch);

            assertEquals(new Constant(expected[i]),
                    evaluator.evaluate(c, env),
                    "Failed operator: " + operators[i]);
        }

        env.put(y, new Constant(3));

        Conditional c = new Conditional(
                x, y, "==", ifBranch, elseBranch);

        assertEquals(new Constant(42), evaluator.evaluate(c, env));
    }

    @Test
    void testConditionalException() {
        Environment env = new Environment();
        EvaluationVisitor evaluator = new EvaluationVisitor();

        Conditional c = new Conditional(
                new Variable("x"),
                new Constant(4),
                "<",
                new Scope(new Constant(42)),
                new Scope(new Constant(10)));

        assertThrows(IllegalConditionException.class,
                () -> evaluator.evaluate(c, env));
    }

    @Test
    public void testFunction() throws Exception {
        Environment env = new Environment();
        CalculatorParser parser = new CalculatorParser();
        EvaluationVisitor evaluator = new EvaluationVisitor();

        FunctionDeclaration function = (FunctionDeclaration) parser.parse("function sum(x,y)", env);

        function.getSequence().addToSequence(parser.parse("x + y = z", env));

        function.getSequence().addToSequence(parser.parse("z * 2", env));

        env.addFunction(function);

        SymbolicExpression functionCall = parser.parse("sum(3,4)", env);

        SymbolicExpression result = evaluator.evaluate(functionCall, env);

        assertEquals(new Constant(14), result);

        assertFalse(env.containsKey(new Variable("x")));
        assertFalse(env.containsKey(new Variable("y")));
        assertFalse(env.containsKey(new Variable("z")));
    }

    @Test
    void testScopeEvaluation() throws Exception {
        Environment env = new Environment();
        CalculatorParser parser = new CalculatorParser();
        EvaluationVisitor evaluator = new EvaluationVisitor();

        assertEquals(new Constant(5), evaluator.evaluate(parser.parse("{2 + 3}", env), env));

        assertEquals(new Constant(2), evaluator.evaluate(parser.parse("{1 = x} + {1 = x}", env), env));

        assertEquals(new Addition(new Constant(1), new Variable("x")),
                evaluator.evaluate(parser.parse("{1 = x} + {x}", env), env));

        assertEquals(new Constant(1), evaluator.evaluate(parser.parse("{{1 = x} = x}", env), env));

        assertEquals(new Constant(3), evaluator.evaluate(parser.parse("{(2 = x) + {1 = x}}", env), env));

        assertEquals(new Constant(10), evaluator.evaluate(parser.parse(
                "(1 = x) + {(2 + x = x) + {3 + x = x}}", env), env));
    }

    @Test
    void testScopeGlobal() throws Exception {
        Environment env = new Environment();
        CalculatorParser parser = new CalculatorParser();
        EvaluationVisitor evaluator = new EvaluationVisitor();

        evaluator.evaluate(parser.parse("{{1 = x} = x} = y", env), env);

        assertEquals(new Variable("x"), evaluator.evaluate(parser.parse("x", env), env));

        assertEquals(new Constant(1), evaluator.evaluate(parser.parse("y", env), env));

        assertFalse(env.containsKey(new Variable("x")));
    }

    @Test
    void testConditionalBranchEvaluation() throws Exception {
        Environment env = new Environment();
        CalculatorParser parser = new CalculatorParser();
        EvaluationVisitor evaluator = new EvaluationVisitor();

        assertEquals(new Constant(5),evaluator.evaluate(parser.parse("if 3 > 1 {5} else {1 / 0}", env), env));

        assertEquals(new Constant(5),evaluator.evaluate(parser.parse("if 1 > 3 {1 / 0} else {5}", env), env));
    }

    @Test
    void testUndefinedConditional() throws Exception {
        Environment env = new Environment();
        CalculatorParser parser = new CalculatorParser();
        EvaluationVisitor evaluator = new EvaluationVisitor();

        SymbolicExpression expression = parser.parse("if x > 3 {1} else {0}", env);

        assertThrows(IllegalConditionException.class,
                () -> evaluator.evaluate(expression, env));
    }

}