//package Arrays.java.Arr.java.BinarySearch.java;


public class Sqrt {
    public static void main(String[] args) {
        int x = 4;//1,2,3,4
        int low = 1 , high = x;//1,4
       while(low<=high)//1<=4||3<=4||3!<=2
       {
         int mid = (low+high)/2;//5/2=2||3
         int val = (mid*mid);//4||9
         if(val<=x)//4<=4||9!<=4
         {
            low= mid+1;//2+1=3
         }
         else
         {
            high = mid-1;//3-1=2
         }
       }  
       System.out.println(high); //2
    }
}
