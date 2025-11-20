//package .vscode.BinarySearch;

public class binaryalgo {
    public static int binarysearc(int nums[] , int target){
        int low = 0, high = nums.length - 1;
        while(low <= high)
        {
          int mid = (low + high) /2;
          if(nums[mid] == target)
          {
              return mid;
          }else if(target > nums[mid])
          {
              low = mid + 1;
          }else{
            high = mid - 1;
          }
          
        }
           return -1;
    }
    public static void main(String args[]){
     //binary search algorithm
     int nums[] = {-1, 0, 5, 3, 8, 11};
     int target = 9;

     System.out.println(binarysearc(nums, target));
    } 
}
