//package .vscode.BinarySearch;

public class nooftimesrotate {
    public static int noofrotaion(int arr[]){
        //This is TC: O(N^2) Optimize it by binary search
        // int count = 0;
        // for(int i = 0; i < arr.length; i++)
        // {
        // for(int j = i + 1; j < arr.length; j++)
        // {
        //    if(arr[i] > arr[j])
        //    {
        //       count++;
        //       break;
        //    }
        // }
        // }
        //     return count;
        //same approach of find minumum in sorted rotated array
        //TO FIND THE NO OF ROTATION IN THE ARRAY RETURN THE MINIMUM INDEX OF THE ARRAY 
        int low = 0, high = arr.length - 1;
        int ans = Integer.MAX_VALUE;
        int index = -1;
        while (low <= high) {
            int mid = (low + high) / 2;//mid = 2
            //search space is already sorted
            //then arr[low] will always be
            //the minimum in that search space:  //Dry Run ex: [5, 1, 2, 3, 4]
            if (arr[low] <= arr[high]) { 
                if (arr[low] < ans) {
                    index = low;
                    ans = arr[low];
                }
                break;
            }

            //if left part is sorted:
            if (arr[low] <= arr[mid]) {
                // keep the minimum:
                if (arr[low] < ans) {
                    index = low;
                    ans = arr[low];
                }

                // Eliminate left half:
                low = mid + 1;
            } else { //if right part is sorted:

                // keep the minimum:
                if (arr[mid] < ans) {
                    index = mid;
                    ans = arr[mid];
                }

                // Eliminate right half:
                high = mid - 1;
            }
        }
        return index;
    }

    public static void main(String args[]){
        int arr[] = {5, 1, 2, 3, 4};
       // System.out.println("Array is rotated by  : " + noofrotaion(arr)+ " Times ");
       System.out.print("Array is rotated by : " + noofrotaion(arr) + " Times");
    }
    
}
