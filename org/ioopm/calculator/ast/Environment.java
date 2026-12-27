package org.ioopm.calculator.ast;

import java.util.*;

public class Environment extends HashMap<Variable, SymbolicExpression> {
    private Map<String,FunctionDeclaration> functions = new HashMap<>();

    public String toString() {

        StringBuilder sb = new StringBuilder();
        sb.append("Variables: ");
        TreeSet<Variable> vars = new TreeSet<>(this.keySet());
        for (Variable v : vars) {
            sb.append(v.getName());
            sb.append(" = ");
            sb.append(this.get(v));
            sb.append(", ");
        }
        return sb.toString();
    }

    public void addFunction(FunctionDeclaration function){
        functions.put(function.getName(), function);
    }
    public FunctionDeclaration getFunction(String name){
        return functions.get(name);
    }
}