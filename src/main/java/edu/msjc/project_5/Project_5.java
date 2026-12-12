package edu.msjc.project_5;

import java.io.*;
import java.util.*;

public class Project_5 {
    
   
    public static void write_whole(String path, ArrayList<BigDecimal> numbers){
        
        BufferedWriter OutputFile = null;
        
        
        try{
            OutputFile = new BufferedWriter(new FileWriter(path));
            
            for(int I = 0; I < numbers.size(); I++){                
                BigDecimal number = numbers.get(I);
                 
                OutputFile.write(number.wholeNumber() + "\n");

            }
            
            
        }catch(IOException a){
            
            System.out.println("Error reading file");
            
        }finally{
            try{
                OutputFile.close();
            }catch(IOException a){
                System.out.println("Error closing file");
                
            }
        }
        
    }
    
    public static void write_fraction(String path, ArrayList<BigDecimal> numbers){
        
        BufferedWriter OutputFile = null;
        
        
        try{
            OutputFile = new BufferedWriter(new FileWriter(path));
            
            for(int I = 0; I < numbers.size(); I++){                
                BigDecimal number = numbers.get(I);
                 
                OutputFile.write(number.fraction() + "\n");

            }
            
            
        }catch(IOException a){
            
            System.out.println("Error reading file");
            
        }finally{
            try{
                OutputFile.close();
            }catch(IOException a){
                System.out.println("Error closing file");
                
            }
        }
        
    }
    
    
    
    public static void main(String[] args) {
        
        String path_whole = "wholeNumbers.txt";
        String path_fraction = "fraction.txt";
        String path_numbers = "numbersFloat.txt";
        
        BufferedReader InputFile = null;
        String number;
        
        ArrayList<BigDecimal> number_list = new ArrayList<>(); 

        try{
            InputFile = new BufferedReader(new FileReader(path_numbers));
            
            while((number = InputFile.readLine()) != null){
   
                number_list.add(new BigDecimal(number));
            }
            
            write_fraction(path_fraction, number_list);
            write_whole(path_whole, number_list);
           
        }catch(FileNotFoundException a){
            
            System.out.println("File not found");
       
        }catch(IOException a){
            
            System.out.println("Error reading file");
            
        }finally{
            try{
                InputFile.close();
            }catch(IOException a){
                System.out.println("Error closing file");
                
            }
        }

    }
    
    
    
}
