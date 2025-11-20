//package .vscode.BinarySearch;
public class capcitytoship {
    public static int finddays(int arr[], int mid){   
        int days = 1;
        int load  = 0;
        for(int i = 0; i < arr.length; i++)
        {
         if(load + arr[i] > mid) 
         {
         days = days + 1;
         load =  arr[i];
         }else{
            load = load + arr[i];
         }
        }
     return days;   
       
    }
    //apply binary search ans in range between sum of all the array
    public static int findans(int arr[], int day){
        //to set the low and high pointer must find max of array and sum of all array elmnt
        int low = Integer.MIN_VALUE;
        int high = 0;
        for(int i = 0; i < arr.length; i++)
        {
           low = Math.max(low, arr[i]);//its give us min of array
           high = high + arr[i];//its give us sum of arr which is high pointer
        }

        while(low <= high)
        {
             int mid = (low + high)/2;
            int noofdays = finddays(arr, mid);
            if(noofdays <= day)
            {
                 high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return low;
    }
    public static void main(String args[]){
        int arr[] = {1,2,3,1,1};
        int day = 4;
        System.out.println("I am the minimum days of capacity : " +findans(arr, day));
    }   
}
