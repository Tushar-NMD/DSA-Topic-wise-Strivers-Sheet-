//package .vscode.BinarySearch;
public class minnoofbuckt {
    //step 1 : check pssible or not 
    public static boolean ispossible(int arr[], int mid, int k, int m){
        int count = 0;
        int noofB = 0;
        for(int i = 0; i < arr.length; i++)
        {
          if(arr[i] <= mid)
          {
            count++;
          }else{
            //if there is not possible then we will decrease the count to = 0
            noofB = noofB + (count/k);
            count = 0;
          }
        }
        //if there is no else part that means the max value all the counter
        //and after the counter must divide to find the bucket
        noofB = noofB + (count/k);

        return noofB >= m;
    }
    //step 2 : binary search apply simply
    public static int flower(int arr[], int k, int m){
        //edge cases 
        int n = arr.length;
        if(m * k >= n) return -1;//out of array

        //find the min and max firstly
        int maxi = Integer.MIN_VALUE, mini = Integer.MAX_VALUE;
        for(int i = 0; i < arr.length; i++)
        {
           maxi = Math.max(arr[i], maxi);
           mini = Math.min(arr[i], mini);
        }
        //now play with binary search
        int low = mini, high = maxi;
        while(low <= high)
        {
             int mid = (low + high)/2;
             //check for possible or not
             if(ispossible(arr, mid, k, m))
             {
                 high = mid - 1;
             }else{
                low = mid + 1;
             }     
        }
        return low;
    }
    public static void main(String args[]){
      int arr[] = {1,10,3,10,2};
      int m = 3;
      int k = 1;
      System.out.println("I am the minimum days : "+flower(arr, k, m));
    }   
}
