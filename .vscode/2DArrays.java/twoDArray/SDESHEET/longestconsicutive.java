//package .vscode.2DArrays.java.twoDArray.SDESHEET;
import java.util.*;
public class longestconsicutive {
    public static void main(String args[]){
        int arr[] = {8,7,6,5,4,3,2,1,0,-1,-1,0};
        //your work is to find the longest length of consicutive elements
           System.out.println(lengthofconsicutive(arr));
    }
    public static int lengthofconsicutive(int arr[]){
        int count = 1;//we are not considering the current element
        int res = 1;//maintain the max 
        Arrays.sort(arr);

        for(int i=1; i<arr.length; i++)
        {
            if(arr[i] == arr[i - 1])
            {
               continue;
            }
           if(arr[i] == arr[i - 1] + 1)
            {
               count++;
            }else
            {
              count = 1;
            }
            res = Math.max(res, count);
        }

           return res;

    }
    
}
