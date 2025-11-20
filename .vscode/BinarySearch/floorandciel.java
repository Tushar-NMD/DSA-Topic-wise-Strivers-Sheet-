//package .vscode.BinarySearch;

public class floorandciel {
    //implement for the floor 
    //floor >> smallest no.in arr >= target
    public static int floorr(int arr[], int target){
        int low = 0, high = arr.length - 1;
        int ans = arr.length;
        while(low <= high)
        {
           int mid = (low + high)/2;
           if(arr[mid] >= target)
           {
              ans = arr[mid];
              high = mid - 1;
           }else{
            low = mid + 1;
           } 
        }
        return ans;
    }
    //implement for the ciel
    //ciel  >> largest no in arr <= target
    public static int floorandciel(int arr[] , int target){
          int low = 0, high = arr.length -1;
          int ans = arr.length;
          while(low <= high)
          {
              int mid = (low + high)/2;
              if(arr[mid] <= target)
              {
                ans = arr[mid];
                 low = mid + 1;
              }else{
                high = mid - 1;
              }
          }
              return ans;
    } 
    public static void main(String args[]){
      int arr[] = {5, 6, 8, 9, 6, 5, 5, 6};
      int target = 7;
      int fllor = floorr(arr,  target);
      int cieel = floorandciel(arr, target);

      System.out.print("cieil  = "+fllor + " " + "floar = ");
      System.out.print(cieel + " ");
    }   
}
