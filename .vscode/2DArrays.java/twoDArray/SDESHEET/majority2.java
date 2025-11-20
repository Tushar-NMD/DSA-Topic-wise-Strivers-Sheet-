//package .vscode.2DArrays.java.twoDArray.SDESHEET;
import java.util.*;
import java.util.ArrayList;

public class majority2 {
    public static void main(String args[]){
        int nums [] = {11, 33, 33, 11, 33, 11};
        //your work is to find the majority elemnt thats are appearing more than n/3 times 
        //and return in list
      List<Integer> ans = majoritytwo(nums);
      for(int i = 0; i<ans.size(); i++)
      {
           System.out.print(ans.get(i)  + " ");
      }

    }
    public static List<Integer> majoritytwo(int nums[]){
        ArrayList <Integer> list = new ArrayList<>();
           int n  = nums.length;
        for(int i = 0; i<nums.length; i++)
        {
           if(list.size() == 0 || list.size()!= nums[i])
           {
               int count = 0;
               for(int j = 0; j<nums.length; j++)
               {
                  if(nums[i] == nums[j])
                  {
                   count++;
                  }
               }
               if(count > n/3)
               {
                 list.add(nums[i]);
               }
               if(list.size() == 2)
               {
                    break;
               }
           }
        }
        return list;

    }
    
}
