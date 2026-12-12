package edu.msjc.project_5;

public class Char {
    //data
    private char chara;
    
    //constructors
    public Char(){
        try{
            this.setChar(0);
        }catch(CharException A){
            System.out.println(A.getMessage());
        }
    }
    
    public Char(char c){
        try{
            this.setChar(c);
        }catch(CharException A){
            System.out.println(A.getMessage());
        }
    }
    
    public Char(int c){
        try{
            this.setChar(c);
        }catch(CharException A){
            System.out.println(A.getMessage());
        }
    }
    
    public Char(Char c){
        try{
            this.setChar(c);
        }catch(CharException A){
            System.out.println(A.getMessage());
        }
    }
    
    public Char(String c){
        try{
            this.setChar(c.charAt(0));
        }catch(CharException A){
            System.out.println(A.getMessage());
        }
    }
    
    //mutators
    public void setChar(final Char c)
        throws CharException{     
        if(c.toInt() < 32 || c.toInt() > 127) throw new CharException("invalid character");
        
        this.chara = c.chara;
    }
    
    public void setChar(char c)
        throws CharException{     
        if(c < 32 || c > 127) throw new CharException("invalid character");
        
        this.chara = c;
    }
    
    public void setChar(int c)
        throws CharException{     
        char result = (char) (c + '0');
        if(result < 32 || result > 127) throw new CharException("invalid character");
        
        this.chara = result;
    }
    
    //accessors
    public char toChar(){
        return this.chara;
    }
    
    public int toInt(){
        return this.chara - '0';
    }
    
    public String toString(){
        return String.valueOf(this.chara);
    }
    
    public String toHexString(){
        return Integer.toHexString(this.chara);
    }
    
    public String add(char c){
        return "" + this.chara + c;
    }
    
    public String add(final Char c){
        return "" + this.chara + c.chara;
    }
    
}
