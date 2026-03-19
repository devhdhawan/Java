package Exceptions;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class CheckedException {
    public static void readConfig(){
        try{
        FileReader file = new FileReader("db_config.json");
        System.out.println(file);
        }catch(FileNotFoundException e){
            System.out.println(e);
        }finally{
            System.out.println("Read Config Succesful!!");
        }
        
    }
    public static void main(String[] args){
        
        readConfig();
    }
}
