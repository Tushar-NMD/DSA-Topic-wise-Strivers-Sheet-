//package .vscode.BinarySearch;
                           //HARD //
public class bookallocation {
    public static int tochechdays(int arr[], int mid){
        int sum = 0 ,  count = 1;
        for(int i = 0; i < arr.length; i++)
        {
           if(sum + arr[i]<= mid)
           {
             sum = sum + arr[i];

           }else{
              count++;
              sum = arr[i];
           }
        }
        return count;
    }
    public static int findans(int arr[], int m){
        //first find the maxi for low pointer
        //then sum up all and set high pointer to sum 
          int max = 0, sumup = 0;
        for(int i = 0; i < arr.length; i++)
        {
           sumup = sumup + arr[i];
           max = Math.max(max, arr[i]);
        }
        int low = max, high = sumup;
        while(low <= high)
        {
           int mid = (low + high)/2;
          int finalans = tochechdays(arr, mid);
          if(finalans > m)
          {
             low = mid + 1;
          }else {
           high = mid - 1;
          }
        }
        return low;

    }
    public static void main(String args[]){
        int arr[] = {25, 46, 28, 49, 24};
        int m = 4;
        System.out.println(findans(arr, m));
    }
    
}
