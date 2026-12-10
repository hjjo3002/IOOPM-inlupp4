
import static org.junit.jupiter.api.Assertions.*;
import org.ioopm.calculator.ast.*;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;


public class AstTests{
    Environment env = new Environment();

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




    @BeforeAll
    static void initAll() {
    }

    @BeforeEach 
    void init() {
        env = new Environment();
    }

    @Disabled 
    @AfterAll 
    static void afterAll(){

    }

    @AfterEach 
    void afterEach(){

    }

    //getName tests:
    @Test 
    void getNameAddition(){
        assertEquals("+", sb1.getName());
    }
    @Test 
    void getNameSubtraction(){
        System.out.println(sb1.getName());
        assertEquals("-", sb2.getName());
    }
    
    @Test 
    void getNameMultiplication(){
        assertEquals("*", sb4.getName());
    }
    @Test 
    void getNameDivision(){
        assertEquals("/", sb3.getName());
    }

    @Test 
    void getNameFalse(){
        assertNotEquals("/", sb1.getName());
        assertNotEquals("*", sb1.getName());
        assertNotEquals("-", sb1.getName());
    }

    @Test 
    void getNameSin(){
        assertEquals("Sin", sb5.getName());
    }
    @Test 
    void getNameCos(){
        assertEquals("Cos", sb6.getName());
    }
    @Test 
    void getNameExp(){
        assertEquals("Exp", sb7.getName());
    }
    @Test 
    void getNameLog(){
        assertEquals("Log", sb8.getName());
    }
    @Test 
    void getNameNegation(){
        assertEquals("-", sb9.getName());
    }

    @Test 
    void getNameCommands(){
        assertEquals("Quit", Quit.instance().getName());
        assertEquals("Vars", Vars.instance().getName());
        assertEquals("Clear", Clear.instance().getName());
    }

    //isConstant 
    @Test 
    void isConstantFalse(){
        assertFalse(sb1.isConstant());
        assertFalse(sb3.isConstant());
        assertFalse(sb4.isConstant());
        assertFalse(sb9.isConstant());
    }

    @Test 
    void isConstantCommand(){
        assertFalse(Quit.instance().isConstant());
    }

    @Test 
    void isConstantTrue(){
        assertFalse(sb10.isConstant());
        assertTrue(sb11.isConstant());
        assertTrue(sb12.isConstant());
        assertTrue(sb13.isConstant());
    }
    
    //prioity
    @Test 
    void getPrioBinary(){
        assertEquals(50 ,sb1.getPriority());
        assertEquals(50 ,sb2.getPriority());
        assertEquals(100 ,sb3.getPriority());
        assertEquals(100 ,sb4.getPriority());
    }
    @Test 
    void getPrioUnary(){
        assertEquals(100 ,sb5.getPriority());
        assertEquals(100 ,sb6.getPriority());
        assertEquals(100 ,sb7.getPriority());
        assertEquals(100 ,sb8.getPriority());
    }
    @Test 
    void getPrioAssignment(){
        assertEquals(10 ,sb14.getPriority()); 
    }
    
    //getValue
    @Test
    void getValueConstant(){
        assertEquals(4.0, sb15.getValue());
    }

    @Test 
    void getValueWithEval(){
        SymbolicExpression sb16Eval = sb16.eval(env);
        assertEquals(1.0, sb16Eval.getValue());
    }

    //isCommand
    @Test 
    void isCommand(){
        assertFalse(sb1.isCommand());
        assertTrue(sb17.isCommand());
        assertTrue(sb18.isCommand());
        assertTrue(sb19.isCommand());
    }

    @Test 
    void isQuit(){
        assertTrue(sb17.isQuit());
        assertFalse(sb17.isVars());
        assertFalse(sb17.isClear());
    }
    @Test 
    void isVars(){
        assertFalse(sb18.isQuit());
        assertTrue(sb18.isVars());
        assertFalse(sb18.isClear());
        
    } 
    @Test 
    void isClear(){
        assertFalse(sb19.isQuit());
        assertFalse(sb19.isVars());
        assertTrue(sb19.isClear());
    }

    
    
    //equals
    @Test 
    void equalsBinary(){
        assertTrue(sb1.equals(sb1copy));
        assertFalse(sb1.equals(sb1falsecopy));
    }

    @Test 
    void equalsUnary(){
        assertTrue(sb5.equals(sb5copy));
        assertFalse(sb5.equals(sb5falsecopy));

    }
    @Test 
    void equalsVariable(){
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

        assertNotEquals(new Sin(new Constant(5)),new Cos(new Constant(5)));

        assertNotEquals(new Constant(5), new Variable("x"));
        assertNotEquals(sb1, null);
        assertNotEquals(sb1, "hej");
    }

    @Test
    void equalsBinaryOrder() {
        SymbolicExpression A = new Subtraction(new Constant(5), new Constant(37));
        SymbolicExpression B = new Subtraction(new Constant(37), new Constant(5));

        assertNotEquals(A,B);
    }

    //toString
        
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

    //eval
    @Test 
    
    void evalBinary(){
        assertEquals(new Constant(42.0), sb1.eval(env));
        assertEquals(new Constant(-32), sb2.eval(env));
        assertEquals(new Division(new Variable("x"), new Constant(37)), sb3.eval(env));
        assertEquals(new Constant(185.0), sb4.eval(env));
        assertEquals(new Constant(5),new Division(new Constant(10), new Constant(2)).eval(env));

    }

    @Test 
    void evalUnary(){
        assertEquals(new Constant(-1), sb9.eval(env));
        assertEquals(new Constant(0), sb8.eval(env));
        assertEquals(new Constant(-1), sb6.eval(env));

        assertEquals(1.0,new Sin(new Constant(Math.PI / 2)).eval(env).getValue());
        assertEquals(Math.E,new Exp(new Constant(1)).eval(env).getValue());
        assertEquals(-1.0,new Cos(new Constant(Math.PI)).eval(env).getValue());
    }

    @Test 
    void evalVarible(){
        SymbolicExpression A = new Assignment(new Constant(1), new Variable("z"));
        SymbolicExpression B = new Assignment(new Multiplication(new Constant(2), sb3), new Variable("z"));
        assertEquals("1.0", A.eval(env).toString());
        assertEquals("2.0 * (x / 37.0)", B.eval(env).toString());

        assertEquals(new Sin(new Variable("x")), new Sin(new Variable("x").eval(env)));
    }
    @Test
    void evalAssignment() {
        sb14.eval(env);
        assertEquals(new Constant(4), env.get(new Variable("z")));
        assertEquals(new Constant(4), new Variable("z").eval(env));
    }
    @Test
void testSubtractionParentheses() {
    SymbolicExpression A = new Subtraction(new Constant(10),new Subtraction(new Constant(5), new Constant(2)));
    assertEquals("10.0 - (5.0 - 2.0)", A.toString());
}

@Test
void testDivisionParentheses() {
    SymbolicExpression A = new Division(new Constant(10),new Division(new Constant(5), new Constant(2)));
    assertEquals("10.0 / (5.0 / 2.0)", A.toString());
}
}