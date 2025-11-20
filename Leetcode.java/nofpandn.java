//package Leetcode.java;

public class nofpandn {
    public static void main(String args[]){
        int arr[] = {-1,-2,2,6,4};
        System.out.print("maximum no of positive and negative is printed  = "+ negandpos(arr));

    }
    public static int negandpos(int arr[]){
        int count1 =0, count2=0;
        for(int i=0; i<arr.length; i++)
        {
          if(arr[i] < 0)
          {
            count1++;
          }
        }
        for(int i=0; i<arr.length; i++)
        {
           if(arr[i] > 0)
           {
              count2++;
           }
        }
       // return
       int res =  Math.max(count1, count2);
       return res;

    }
    
}
