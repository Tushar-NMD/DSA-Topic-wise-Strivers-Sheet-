//package .vscode.BinarySearch;

public class upperbound {
    public static int upperboundd(int arr[] , int target){
        int low = 0 ;
        int high = arr.length - 1;
        int n = arr.length;
        int ans = arr.length;//if there is no target we reutn the length of the arr

//implement upper bound with the help of binary search
        while(low <= high)
        {
          int mid = (low + high)/2;
          if(arr[mid] > target)
          {
              ans = mid;
              high = mid - 1;
          }else{
            low = mid + 1;
          }
        }
        return ans;
    }
    public static void main(String args[]){
        int arr[] = {3,5,8,9,15,19};
        int target = 9;
        System.out.println("I am the upper bound : "+upperboundd(arr, target));

    }
    
}
