package org.ioopm.calculator.parser;

import org.ioopm.calculator.ast.*;

import java.io.StreamTokenizer;
import java.io.StringReader;
import java.io.IOException;

import java.util.*;

/**
 * Represents the parsing of strings into valid expressions defined in the AST.
 */
public class CalculatorParser {
    private StreamTokenizer st;
    private Environment vars;
    private static char MULTIPLY = '*';
    private static char ADDITION = '+';
    private static char SUBTRACTION = '-';
    private static char DIVISION = '/';
    private static String NEG = "Neg";
    private static char NEGATION = '-';
    private static String SIN = "Sin";
    private static String COS = "Cos";
    private static String LOG = "Log";
    private static String EXP = "Exp";
    private static char ASSIGNMENT = '=';

    // unallowerdVars is used to check if variabel name that we
    // want to assign new meaning to is a valid name eg 3 = Quit
    // or 10 + x = L is not allowed
    private final ArrayList<String> unallowedVars = new ArrayList<String>(Arrays.asList("Quit",
            "Vars",
            "Clear", "Cos", "Sin", "Log", "if", "else"));

    /**
     * Used to parse the inputted string by the Calculator program
     * 
     * @param inputString the string used to parse
     * @param vars        the Environment in which the variables exist
     * @return a SymbolicExpression to be evaluated
     * @throws IOException by nextToken() if it reads invalid input
     */
    public SymbolicExpression parse(String inputString, Environment vars) throws IOException {
        this.st = new StreamTokenizer(new StringReader(inputString)); // reads from inputString via stringreader.
        this.vars = vars;
        this.st.ordinaryChar('-');
        this.st.ordinaryChar('/');
        this.st.eolIsSignificant(true);
        SymbolicExpression result = statement(); // calls to statement
        return result; // the final result
    }

    /**
     * Checks wether the token read is a command or an assignment
     * 
     * @return a SymbolicExpression to be evaluated
     * @throws IOException          by nextToken() if it reads invalid input
     * @throws SyntaxErrorException if the token parsed cannot be turned into a
     *                              valid expression
     */
    private SymbolicExpression statement() throws IOException {
        SymbolicExpression result;
        this.st.nextToken();

        if (this.st.ttype == StreamTokenizer.TT_EOF) {
            throw new SyntaxErrorException("Expected an expression");
        }

        if (this.st.ttype == StreamTokenizer.TT_WORD) {

            if (this.st.sval.equals("Quit") ||
                    this.st.sval.equals("Vars") ||
                    this.st.sval.equals("Clear")) {

                result = command();

            } else if (this.st.sval.equals("function")) {

                result = functionParse();

            } else if (this.st.sval.equals("end")) {

                result = End.instance();

            } else {
                result = assignment();
            }

        } else {
            result = assignment();
        }

        if (this.st.nextToken() != StreamTokenizer.TT_EOF) {
            throw new SyntaxErrorException("Unexpected token");
        }

        return result;
    }

    /**
     * Checks what kind of command that should be returned
     * 
     * @return an instance of Quit, Clear or Vars depending on the token parsed
     * @throws IOException by nextToken() if it reads invalid input
     */
    private SymbolicExpression command() throws IOException {
        if (this.st.sval.equals("Quit")) {
            return Quit.instance();
        } else if (this.st.sval.equals("Clear")) {
            return Clear.instance();
        } else {
            return Vars.instance();
        }
    }

    /**
     * Checks wether the token read is an assignment between 2 expression and
     * descend into the right hand side of '='
     * 
     * @return a SymbolicExpression to be evaluated
     * @throws IOException          by nextToken() if it reads invalid input
     * @throws SyntaxErrorException if the token parsed cannot be turned into a
     *                              valid expression,
     *                              the variable on rhs of '=' is a number or
     *                              invalid variable
     */
    private SymbolicExpression assignment() throws IOException {
        SymbolicExpression result = expression();
        this.st.nextToken();
        while (this.st.ttype == ASSIGNMENT) {
            this.st.nextToken();
            if (this.st.ttype == this.st.TT_NUMBER) {
                throw new SyntaxErrorException("Error: Numbers cannot be used as a variable name");
            } else if (this.st.ttype != this.st.TT_WORD) {
                throw new SyntaxErrorException("Error: Not a valid assignment of a variable"); // this handles faulty
                                                                                               // inputs after the equal
                                                                                               // sign eg. 1 = (x etc
            } else {
                if (this.st.sval.equals("ans")) {
                    throw new SyntaxErrorException("Error: ans cannot be redefined");
                }
                SymbolicExpression key = identifier();
                result = new Assignment(result, key);
            }
            this.st.nextToken();
        }
        this.st.pushBack();
        return result;
    }

    /**
     * Check if valid identifier for variable and return that if so
     * 
     * @return a SymbolicExpression that is either a named constant or a new
     *         variable
     * @throws IOException                by nextToken() if it reads invalid input
     * @throws IllegalExpressionException if you try to redefine a string that isn't
     *                                    allowed
     */
    private SymbolicExpression identifier() throws IOException {
        SymbolicExpression result;

        if (this.unallowedVars.contains(this.st.sval)) {
            throw new IllegalExpressionException("Error: cannot redefine " + this.st.sval);
        }

        if (Constants.namedConstants.containsKey(this.st.sval)) {
            result = new NamedConstant(st.sval, Constants.namedConstants.get(st.sval));
        } else {
            result = new Variable(this.st.sval);
        }
        return result;
    }

    /**
     * Checks wether the token read is an addition or subtraction
     * and then continue on with the right hand side of operator
     * 
     * @return a SymbolicExpression to be evaluated
     * @throws IOException by nextToken() if it reads invalid input
     */
    private SymbolicExpression expression() throws IOException {
        SymbolicExpression result = term();
        this.st.nextToken();
        while (this.st.ttype == ADDITION || this.st.ttype == SUBTRACTION) {
            int operation = st.ttype;
            this.st.nextToken();
            if (operation == ADDITION) {
                result = new Addition(result, term());
            } else {
                result = new Subtraction(result, term());
            }
            this.st.nextToken();
        }
        this.st.pushBack();
        return result;
    }

    /**
     * Checks wether the token read is an Multiplication or
     * Division and then continue on with the right hand side of
     * operator
     * 
     * @return a SymbolicExpression to be evaluated
     * @throws IOException by nextToken() if it reads invalid input
     */
    private SymbolicExpression term() throws IOException {
        SymbolicExpression result = primary();
        this.st.nextToken();
        while (this.st.ttype == MULTIPLY || this.st.ttype == DIVISION) {
            int operation = st.ttype;
            this.st.nextToken();

            if (operation == MULTIPLY) {
                result = new Multiplication(result, primary());
            } else {
                result = new Division(result, primary());
            }
            this.st.nextToken();
        }
        this.st.pushBack();
        return result;
    }

    /**
     * Checks wether the token read is a parantheses and then
     * continue on with the expression inside of it or if the
     * operation is an unary operation and then continue on with
     * the right hand side of that operator else if it's a
     * number/identifier
     * 
     * @return a SymbolicExpression to be evaluated
     * @throws IOException          by nextToken() if it reads invalid input
     * @throws SyntaxErrorException if the token parsed cannot be turned into a
     *                              valid expression,
     *                              missing right parantheses
     */
    private SymbolicExpression primary() throws IOException {
        SymbolicExpression result;

        if (this.st.ttype == '{') {
            this.st.nextToken();
            result = assignment();

            if (this.st.nextToken() != '}') {
                throw new SyntaxErrorException("expected '}'");
            }

            result = new Scope(result);

        } else if (this.st.ttype == '(') {
            this.st.nextToken();
            result = assignment();

            if (this.st.nextToken() != ')') {
                throw new SyntaxErrorException("expected ')'");
            }

        } else if ("if".equals(this.st.sval)) {
            result = conditional();

        } else if (this.st.ttype == NEGATION) {
            result = unary();

        } else if (this.st.ttype == StreamTokenizer.TT_WORD) {

            if (st.sval.equals(SIN) ||
                    st.sval.equals(COS) ||
                    st.sval.equals(EXP) ||
                    st.sval.equals(NEG) ||
                    st.sval.equals(LOG)) {

                result = unary();

            } else {
                String name = this.st.sval;
                result = identifier();

                if (this.st.nextToken() == '(') {
                    result = functionCall(name);
                } else {
                    this.st.pushBack();
                }
            }

        } else {
            this.st.pushBack();
            result = number();
        }

        return result;
    }

    /**
     * Checks what type of Unary operation the token read is and
     * then continues with the expression that the operator holds
     * 
     * @return a SymbolicExpression to be evaluated
     * @throws IOException by nextToken() if it reads invalid input
     */
    private SymbolicExpression unary() throws IOException {
        SymbolicExpression result;
        int operationNeg = st.ttype;
        String operation = st.sval;
        this.st.nextToken();
        if (operationNeg == NEGATION || operation.equals(NEG)) {
            result = new Negation(primary());
        } else if (operation.equals(SIN)) {
            result = new Sin(primary());
        } else if (operation.equals(COS)) {
            result = new Cos(primary());
        } else if (operation.equals(LOG)) {
            result = new Log(primary());
        } else {
            result = new Exp(primary());
        }
        return result;
    }

    /**
     * Checks if the token read is a number - should always be a number in this
     * method
     * 
     * @return a SymbolicExpression to be evaluated
     * @throws IOException          by nextToken() if it reads invalid input
     * @throws SyntaxErrorException if the token parsed cannot be turned into a
     *                              valid expression,
     *                              expected a number which is not present
     */
    private SymbolicExpression number() throws IOException {
        this.st.nextToken();
        if (this.st.ttype == this.st.TT_NUMBER) {
            return new Constant(this.st.nval);
        } else {
            throw new SyntaxErrorException("Error: Expected number");
        }
    }

    private SymbolicExpression conditional() throws IOException {
        // Läs lhs
        this.st.nextToken();
        SymbolicExpression lhs;

        if (this.st.ttype == StreamTokenizer.TT_WORD) {
            lhs = identifier();
        } else if (this.st.ttype == StreamTokenizer.TT_NUMBER) {
            lhs = new Constant(this.st.nval);
        } else {
            throw new SyntaxErrorException("Expected identifer or number");
        }

        // SymbolicExpression lhs = new Variable(this.st.sval);

        // Läs operatorn
        this.st.nextToken();
        String operator;

        if (this.st.ttype == '<') {
            if (this.st.nextToken() == '=') {
                operator = "<=";
            } else {
                this.st.pushBack();
                operator = "<";
            }

        } else if (this.st.ttype == '>') {
            if (this.st.nextToken() == '=') {
                operator = ">=";
            } else {
                this.st.pushBack();
                operator = ">";
            }

        } else if (this.st.ttype == '=') {
            if (this.st.nextToken() != '=') {
                throw new SyntaxErrorException("Expected '=='");
            }

            operator = "==";

        } else {
            throw new SyntaxErrorException("Invalid operator");
        }

        // Läs rhs
        this.st.nextToken();
        // System.out.println("Current token: " + this.st);

        SymbolicExpression rhs;

        if (this.st.ttype == StreamTokenizer.TT_WORD) {
            rhs = identifier();
        } else if (this.st.ttype == StreamTokenizer.TT_NUMBER) {
            rhs = new Constant(this.st.nval);
        } else {
            throw new SyntaxErrorException("Expected identifer or number");
        }
        // Parsa if-scopet
        if (this.st.nextToken() != '{') {
            throw new SyntaxErrorException("Expected '{'");
        }

        Scope ifBranch = (Scope) primary();

        // Kontrollera else
        if (this.st.nextToken() != StreamTokenizer.TT_WORD
                || !"else".equals(this.st.sval)) {
            throw new SyntaxErrorException("Expected 'else'");
        }

        // Parsa else-scopet
        if (this.st.nextToken() != '{') {
            throw new SyntaxErrorException("Expected '{'");
        }

        Scope elseBranch = (Scope) primary();

        return new Conditional(lhs, rhs, operator, ifBranch, elseBranch);
    }

    private SymbolicExpression functionParse() throws IOException {
        this.st.nextToken();

        if (this.st.ttype != StreamTokenizer.TT_WORD) {
            throw new SyntaxErrorException("Incorrect function name");
        }

        String functionName = this.st.sval;

        if (this.st.nextToken() != '(') {
            throw new SyntaxErrorException("Expected '(' after function name");
        }

        ArrayList<Variable> parameter = new ArrayList<>();

        this.st.nextToken();

        while (this.st.ttype != ')') {

            if (this.st.ttype != StreamTokenizer.TT_WORD) {
                throw new SyntaxErrorException("Expected variable");
            }

            parameter.add(new Variable(this.st.sval));

            this.st.nextToken();

            if (this.st.ttype == ')') {
                break;
            }

            if (this.st.ttype != ',') {
                throw new SyntaxErrorException("Need ',' after variable");
            }

            this.st.nextToken();

            if (this.st.ttype == ')') {
                throw new SyntaxErrorException("Need variable after ','");
            }
        }

        return new FunctionDeclaration(functionName, parameter);
    }

    private SymbolicExpression functionCall(String name) throws IOException {

        ArrayList<SymbolicExpression> arguments = new ArrayList<>();

        this.st.nextToken();

        while (this.st.ttype != ')') {

            if (this.st.ttype == StreamTokenizer.TT_NUMBER) {
                arguments.add(new Constant(this.st.nval));
            }

            else if (this.st.ttype == StreamTokenizer.TT_WORD) {
                arguments.add(new Variable(this.st.sval));
            }

            else {
                throw new SyntaxErrorException("Expected argument");
            }

            this.st.nextToken();

            if (this.st.ttype == ')') {
                break;
            }

            if (this.st.ttype != ',') {
                throw new SyntaxErrorException("Expected ',' after argument");
            }

            this.st.nextToken();

            if (this.st.ttype == ')') {
                throw new SyntaxErrorException("Expected argument after ','");
            }
        }

        return new FunctionCall(name, arguments);
    }
}