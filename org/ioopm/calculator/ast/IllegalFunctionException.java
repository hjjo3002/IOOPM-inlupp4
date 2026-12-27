package org.ioopm.calculator.ast;

public class IllegalFunctionException extends RuntimeException{
    public IllegalFunctionException(){
        super();
    }
    public IllegalFunctionException(String msg){
        super(msg);
    }
}