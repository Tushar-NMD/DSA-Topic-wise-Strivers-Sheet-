//package Arrays.java.Arr.java;

import java.util.HashSet;

public class RemoveDupl {
    public static void main(String[] args) {
        int arr[] = {1,1,2,2,2,3,3};//{1,1,2,2,2,3,3};
           HashSet<Integer> set = new HashSet<>();
           //0<7 to 6<7
           for(int i=0; i<arr.length; i++)
           {
            //add unique elmnt 
            //1 2 3
             set.add(arr[i]);

           }
           //3
           int k= set.size();
           int j=0; 
           //x=1 x=2 x=3
           for(int x : set)
           {
            //arr[0]=1
            //arr[1]=2
            //arr[2]=3
              arr[j] = x;
              j++;//1 2 
           }
           //0<3 1<3 2<3
           for(int i=0; i<k; i++)
           {
            //arr[0]=1 arr[1]=2 arr[2]=3
             System.out.print(arr[i] + " ");
           }
    }    
}
//time comp is O(N^2)
//Space com is O(N)
