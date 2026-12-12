package edu.msjc.project_5;

import java.util.ArrayList;

public class BigDecimal {
    
    private ArrayList<Char> charac =  new ArrayList<>();
    
    //constructor
    public BigDecimal(){
        this.setValue("0.0");
    }
    
    public BigDecimal(String value){
        this.setValue(value);
    }
    
    //mutator
    public void setValue(char ch)
        throws BigDecimalException{
        if(ch != '.' && (ch < 32 || ch > 127)) throw new BigDecimalException("Invalid character");
        
        if(this.charac != null){
            this.charac.clear();
        }
        Char c = new Char(ch);
        this.charac.add(c);
    }
    
    public void setValue(String value){   
        if(this.charac != null){
            this.charac.clear();
        }
        for(int I = 0; I < value.length(); I++){
            char charvalue = value.charAt(I);
            Char c = new Char(charvalue);
            this.charac.add(c);
        }
    }
    
    private int findDotPos(ArrayList<Char> ar){
        for(int I = 0; I < ar.size(); I++){
            if(ar.get(I).toChar() == '.'){
                return I;
            }
        }
        return ar.size();
    }
    
    private void pad(ArrayList<Char> ar, int start, int stop, int number){
        int step = stop-start;
        int stepdir = 0;
        try{
            stepdir = step / Math.abs(step);
        }catch(ArithmeticException E){}
        
        if(stepdir >= 0){  
            for(int I = start; I < stop; I += stepdir){
                ar.add(start, new Char(number));
            }
        }else{
            for(int I = start; I > stop; I += stepdir){
                ar.add(start, new Char(number));
            }
        }
        
    }
    
    /**
     * Adds the characters of two BigDecimals together. Uses findDotPos and pad.
     * 
     * @param bd BigDecimal with a defined ArrayList of numbers
     */
    
    public void add(BigDecimal bd){
        ArrayList<Char> bd1 = this.charac;
        ArrayList<Char> bd2 = bd.charac;
        
        int pos1 = findDotPos(bd1);
        int pos2 = findDotPos(bd2);
        
        int difference = Math.abs(pos1 - pos2);
        
        if(pos1 > pos2){
            pad(bd2, 0, difference, 0);           
        }else{
            pad(bd1, 0, difference, 0);   
        }
        
        int difference2 = Math.abs(bd1.size() - bd2.size());
        
        if(bd1.size() > bd2.size()){
            pad(bd2, bd2.size(), bd2.size() - difference2, 0);
        }else{
            pad(bd1, bd1.size(), bd1.size() - difference2, 0);
        }
        
        int carryflag = 0;
        
        try{
            for(int I = bd1.size()-1; I >= 0; I--){
                Char temp = bd1.get(I);
                if(bd1.get(I).toChar() != '.'){
                    int add1 = bd1.get(I).toInt();
                    int add2 = bd2.get(I).toInt();
                    int sum = add1 + add2 + carryflag;
                    if(sum >= 10){
                        sum %= 10;
                        carryflag = 1;
                    }else{
                        carryflag = 0;
                    } 


                    temp.setChar(sum);
                }else{
                    temp.setChar('.');
                }

            }
        }catch(CharException B){
            System.out.println(B.getMessage());
        }
    }
    
    /**
     * Get difference the characters of two BigDecimals. Uses findDotPos and pad.
     * 
     * @param bd BigDecimal with a defined ArrayList of numbers
     */
    
    public void sub(BigDecimal bd){
        ArrayList<Char> bd1 = this.charac;
        ArrayList<Char> bd2 = bd.charac;
        
        int pos1 = findDotPos(bd1);
        int pos2 = findDotPos(bd2);
        
        int difference = Math.abs(pos1 - pos2);
        
        if(pos1 > pos2){
            pad(bd2, 0, difference, 0);           
        }else{
            pad(bd1, 0, difference, 0);   
        }
        
        int difference2 = Math.abs(bd1.size() - bd2.size());
        
        if(bd1.size() > bd2.size()){
            pad(bd2, bd2.size(), bd2.size() - difference2, 0);
        }else{
            pad(bd1, bd1.size(), bd1.size() - difference2, 0);
        }  
        
        
        BigDecimal result = new BigDecimal(bd.toString());
        ArrayList<Char> bd3 = result.charac;
        
        Char current_place = bd3.get(bd3.size() - 1);
        int digit_difference = 10 - current_place.toInt();      
        try{
            current_place.setChar(digit_difference);

            for(int I = bd2.size() - 2; I >= 0; I--){           
                current_place = bd3.get(I);
                if(current_place.toChar() != '.'){
                    digit_difference = 9 - current_place.toInt(); 
                    current_place.setChar(digit_difference);
                }
            }
            
            this.add(result);
            
        }catch(CharException B){
            System.out.println(B.getMessage());
        }
        
   
    }
    
    
    //accessors
    public double toDouble(){
        ArrayList<Char> bd = this.charac;
        
        int pos = findDotPos(bd);
        
        double result = 0;
        int offset;
        int mt = 0;
        double place;
        
        for(int I = bd.size()-1; I >= 0; I--){                     
            offset = (I - pos) * -1;     
            if(offset != 0){
                place = Math.pow(10, offset - mt);
                result += place * bd.get(I).toInt();
            }else{
                mt = 1;
            }
        }
        
        
        return result;
    }
    
    public String toString(){
        String number = "";
        for(int I = 0; I < this.charac.size(); I++){
            number += this.charac.get(I).toChar();
        }
        return number;
    }
    
    public Char at(int index){   
        return this.charac.get(index);       
    }
    
    public int wholeNumber(){
        double number = this.toDouble();        
        return (int) number;       
    }
    
    public double fraction(){
        double number = this.toDouble();  
        double a = (number - this.wholeNumber()) * 100000d;
        double rounded_number = Math.round((a)) / 100000d; 
        return rounded_number;       
    }
}
