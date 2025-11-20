//package Arrays.java.Arr.java;

public class negative {
    public static void main(String args[]){

        int count  = 0;
        int arr[] = {-1,2,3};
        for(int i= 0; i<arr.length; i++)
        {
         if(arr[i] < 0)
         {
            count++;
        //    System.out.print(arr[i]);
         }
        }
        System.out.println(count);

    }
    
}
