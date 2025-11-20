//package .vscode.HashMap;
import java.util.*;
public class unon {
    public static ArrayList<Integer> findunio(int arr1[], int arr2[]){
        //creating the set to store the unique value
        HashSet<Integer> set = new HashSet<>();
       ArrayList<Integer> ans = new ArrayList<>();
        for(int i = 0; i < arr1.length; i++)
        {
             set.add(arr1[i]);
        }
        for(int j = 0; j< arr2.length; j++)
        {
             set.add(arr2[j]);
        }
        //adding in the ans list all of the union 
       for(int s : set)
       {
          ans.add(s);
       }
       return ans;
    }
    public static void main(String args[]){
        int arr1[] = {1,1,2,3};
        int arr2[] = {4,4,5,6};
        System.out.println(findunio(arr1, arr2));
    }
    
}
