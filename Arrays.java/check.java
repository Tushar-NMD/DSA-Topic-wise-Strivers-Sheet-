//package Arrays.java;

public class check {
    public static void main(String args[]){
        int arr[] = {-3, 0, -2};
        
        System.out.println(check(arr));
    }

    public static int check(int arr[]){
        int min = arr[0];
        for(int i = 0; i < arr.length; i++)
        {
            if(min > arr[i])
            {
                  min = arr[i];
            }
        }
         return min;
    }
    
}
