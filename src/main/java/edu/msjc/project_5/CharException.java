package edu.msjc.project_5;

import java.lang.Throwable; 

public class CharException extends Throwable {
    private String except;
    
    public CharException(String Message){
        this.except = Message;
    }
    
    public String getMessage(){
        return this.except;
    }
    
}
