package edu.msjc.project_5;

import java.lang.Throwable; 

public class BigDecimalException extends Throwable {
    private String except;
    
    public BigDecimalException(String Message){
        this.except = Message;
    }
    
    public String getMessage(){
        return this.except;
    }
    
}
