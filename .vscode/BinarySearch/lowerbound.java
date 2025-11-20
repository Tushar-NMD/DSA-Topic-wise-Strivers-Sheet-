//package .vscode.BinarySearch;

public class lowerbound {
    public static int lowerbound(int arr[] , int target){
      //constrains Constraints:
     // 1 ≤ arr.size() ≤ 106
     // 1 ≤ arr[i] ≤ 106
    // 0 ≤ x ≤ arr[n-1]
    //TC O(nlogn) SC: O(1)
        int low = 0, high = arr.length - 1;
        int ans = arr.length;

        while(low <= high)
        { 
          int mid = (low + high)/2;
          if(arr[mid] >= target)
          {
              ans = mid;
              high = mid - 1;
              //return ans;
        //   }else if(arr[mid] > x)
        //   {
        //     high = mid - 1;
          }else{
            low = mid + 1;
          }
        }
             //return ans;
                     return ans;
    }
   
    public static void main(String args[]){
    //  lower bound
    //  int arr[] = {1, 2, 3, 3, 5, 8, 8, 10, 10, 11};
    //  int x = 2;
    int arr[] = {5,7,7,8,8,10};
    int target = 7;
     System.out.println("I am the lower bound : "+lowerbound(arr, target));
     
    }
}
