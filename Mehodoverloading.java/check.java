//package Mehodoverloading.java;
import java.util.*;

public class check {
    public static void main(String args[]){
         check obj = new check();
         int c = obj.multiply(5,4);
         double d = obj.multiply(5.1,4.2);

         System.err.println("return type integer is : multiply " + c);
         System.out.println("return type double is : multiply " + d);

    }
    //return type is integer with name multiply
    public static int multiply(int a, int b){
        return (a * b);

    }
    //return type is double with same name
    public static double multiply(double a, double b){
       return (a * b);
    }
    
}
