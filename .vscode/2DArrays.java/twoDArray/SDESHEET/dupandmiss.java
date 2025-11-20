import java.util.*;
public class dupandmiss {
    public static void main (String args[]){
        int nums[] = {3, 1, 2, 5, 3};
        int ans = 0;
        int n = nums.length;
        HashSet <Integer> set = new HashSet<>();
        for(int num : nums)
        {
            if(set.contains(num))
            {
              ans = num;//3
            }else
            {
               set.add(num);
            }
        }
        System.out.print("Repeated no: "+ans + "   ");
         n = n*(n + 1)/2;
        int sum = 0;
         for(int i =0; i<nums.length; i++)
         {
              sum = sum + nums[i];
         }
         System.out.println( "Missing no :" +(n - sum + ans) + "  ");

    }

    
}
