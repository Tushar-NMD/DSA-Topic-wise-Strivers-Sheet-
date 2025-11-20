import java.util.*;
import java.util.HashSet;
public class Thirdmax {
    public static void main(String args[]){
        int nums[] = {1,2,2,3};
        System.out.println("The third max number is : " +thirdmax(nums));

    }
    public static int thirdmax(int nums[]){

      HashSet <Integer> set = new HashSet <Integer>();
//set will store the unique elmnt
        for(int num : nums)
        {
           set.add(num);
        }
//now create a new arr of set size 
       int arr[] = new int [set.size()];
       //now add all set elmnt into the arr
       int k =0;
       for(int num : set) 
       {
          arr[k] = num;//3 2 1
          k++;
       }
       Arrays.sort(arr);//now 1 2 3
//check if nums length is less than three then simply return the max 
       if(arr.length < 3)
       {
          return arr[arr.length - 1];
       }else
       //if its not less than three then return the arr[2] its sorted array thats why at the second index defintly third largst
       {
           return  arr[arr.length - 3];
       }


    }
    
}
