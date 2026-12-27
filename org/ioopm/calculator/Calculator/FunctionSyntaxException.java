package org.ioopm.calculator.Calculator;

public class FunctionSyntaxException extends RuntimeException{
    public FunctionSyntaxException(){
        super();
    }
    public FunctionSyntaxException(String msg){
        super(msg);
    }
}