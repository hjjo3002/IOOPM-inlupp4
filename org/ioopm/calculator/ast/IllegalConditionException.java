package org.ioopm.calculator.ast;

public class IllegalConditionException extends RuntimeException{
    public IllegalConditionException(){
        super();
    }
    public IllegalConditionException(String msg){
        super(msg);
    }
}