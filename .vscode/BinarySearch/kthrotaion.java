//package .vscode.BinarySearch;

public class kthrotaion {
    public static int kthrotaioninarr(int arr[]){
        //same approach like minimum
        //introduce index to store the index of minimum beacouse this is the kth rotaion
        int low = 0, high = arr.length - 1;
       int  ans = Integer.MAX_VALUE;
         int index = - 1;

       while(low <= high)
       {
           int mid = (low + high)/2;
           if(arr[low] <= arr[high])//no one can lies in between its sorted
           {
              ans = Math.min(ans, arr[low]);//update min
              index = arr[ans];
              break;
           }
           if(arr[low] <= arr[mid])
           {
             ans = Math.min(ans, arr[low]);
             index = arr[ans];

             low = mid + 1;
           }else{
            ans = Math.min(ans, arr[mid]);
            index = arr[ans];

            high = mid - 1;
           }
       }
      // return ans;
      return index;

    }
    public static void main(String args[]){
        int arr[] = {4, 5, 6, 7, 0, 1, 2, 3};
         System.out.println("I am the kth rotation : " + kthrotaioninarr(arr));
    }
    
}
