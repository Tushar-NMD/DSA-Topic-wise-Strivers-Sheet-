//package .vscode.Hash.java;
import java.util.*;
import java.util.HashSet;

public class makezero {
    public static void main (String args[]){
        // return how many times you have to do operation 
        //every time you have to pick the small element from the array 
        //except zero and it should be non negative 
     int nums [] = {1,5,0,3,5};// 0 4 0 2  4//0 2 0 0 0 2 // 0 0 0 0 0
     System.out.println("Number of operation to make the elemenr zero is   :  "+makezerro(nums));

    }
    public static int makezerro(int nums[]){
        //creating hast set to store the distinct elemtn in the set only of integer
             HashSet <Integer> set = new HashSet<Integer>();

        for(int num : nums)
        {
             if(num > 0)
             {
                if(!set.contains(num))//if set is not contaning then simply add the element in the set
                {
                    set.add(num);
                }else//if set is containing that elemnt then simply return move the pointer to the next
                {
                   continue; 
                }
             }
        }
        return set.size();//At the end of the day simpy return the size of the hashset 
        //it is equall to the number of operetion requred to the make the zero 
    }
    
}
