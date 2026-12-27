package org.ioopm.calculator.ast;

import java.util.ArrayList;

public class FunctionDeclaration extends SymbolicExpression{
    private String name;
    private ArrayList<Variable> list;
    private Sequence sequence;

    public FunctionDeclaration(String name, ArrayList<Variable> list){
        this.name = name;
        this.list = list;
        this.sequence = new Sequence(new ArrayList<>());
    }

    public ArrayList<Variable> getParameters(){
        return this.list;
    }

    public String getName(){
        return this.name;
    }

    public Sequence getSequence(){
        return this.sequence;
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visit(this);
    }
    public boolean equals(Object other){
        if(other instanceof FunctionDeclaration){
            return equals((FunctionDeclaration) other);
        }
        return false;
    }
    public boolean equals(FunctionDeclaration other){
        return this.toString().compareTo(other.toString())==0;
    }

}