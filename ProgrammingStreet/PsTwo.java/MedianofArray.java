//package ProgrammingStreet.PsTwo.java;

import java.util.Arrays;

public class MedianofArray { 
    public static void main(String[] args) {
        int arr[] = {3,1,4,1};
        Arrays.sort(arr);//{1,1,3,4,5}
                          //{1,1,3,4}
        if (arr.length%2!=0)//5%2!=0 
        {
            int idx = arr.length/2;//5/2=2
            System.out.println(idx);//2index=3value:
        }else{
            int idx = arr.length/2;//4/2=2
            double median =(double) (arr[idx]+arr[idx-1])/2;//3+2/2=2.5
            System.out.println(median);
        }
        
    }
    
}
