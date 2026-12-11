package org.ioopm.calculator.ast;

public class Clear extends Command{
    private static final Clear theInstance = new Clear();
    private Clear() {}

    public static Clear instance() {
        return theInstance;
    }

    
    @Override 
    public boolean isClear(){
        return true;
    }

    public String getName(){
        return "Clear";
    }

    
    public boolean equals(Object other){
        if(other instanceof Clear){
            return true;
        }
        return false;
    }
    
    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visit(this);
    }
}