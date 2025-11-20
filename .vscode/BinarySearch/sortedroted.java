//package .vscode.BinarySearch;

public class sortedroted {
    public static int searchinroted(int arr[], int target){
        //4,5,6,7,0,1,2
        int low = 0, high = arr.length - 1;
        while(low <= high)
        {
          int mid = (low + high)/2;
          if(arr[mid] == target)
          {
             return mid;
          }
          //left half binary search
          if(arr[low] <= arr[mid])
          {
             if(arr[low] <= target && target <= arr[mid])
             {
                 high = mid - 1;
             }else{
                low = mid + 1;
             }
             //righ half 4,5,6,7,0,1,2
          }else{
            if(arr[mid] <= target && target <= arr[high])
            {
                low = mid + 1;
            }else {
                high = mid - 1;
            }
          }
        }
        return -1;

    }
    public static void main(String args[]){

        int arr[] = {4,5,6,7,0,1,2};
        int target = 0;
        System.out.println("I am the index of target  :"+searchinroted(arr, target));
    }
    
}
