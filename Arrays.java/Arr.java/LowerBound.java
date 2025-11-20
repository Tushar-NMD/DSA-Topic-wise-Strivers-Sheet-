//package Arrays.java.Arr.java;

public class LowerBound {
    public static void main(String[] args) {
        int arr[] = {5,7,7,8,8,10};
        int target = 7;
        int low = 0, high = arr.length-1, ans = -1;
        while (low<=high) 
        {
            int mid = (low+high)/2;
            if (arr[mid]>=target) 
            {
                ans = mid;
                high= mid-1;
            }
            else
            {
                 low= mid+1;
            }   
        }
        System.out.println("Target is at index:"+ans);   
    }
    
}
