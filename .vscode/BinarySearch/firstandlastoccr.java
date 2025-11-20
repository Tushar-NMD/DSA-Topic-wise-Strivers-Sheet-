public class firstandlastoccr {
  public static int first(int arr[], int target){

    int low = 0, high = arr.length - 1;
    int ans = -1;
    while(low <= high)
    {
       int mid = (low + high)/2;
       if(arr[mid] == target)
       {
          ans = mid;
          high = mid - 1;
       }else if(arr[mid] > target)
       {
          high = mid - 1;
       }else{
        low = mid + 1;
       }
    }
      return ans;

  }
  public static int last(int arr[] , int target){
    int low = 0, high = arr.length - 1;
    int ans = -1;
    while(low <= high)
    {
      int mid = (low + high)/2;
      if(arr[mid] == target)
      {
          ans = mid;
          low = mid + 1;
      }else if(arr[mid] > target)
      {
          high = mid - 1;
      }else{
        low = mid + 1;
      }
    }
         return ans;
  }

    public static void main(String args[]){
        int arr[] = {5, 7, 7, 8, 8, 10};
        int target = 8;
      int res [] = new int[2];
       res[0] = first(arr, target);
       res[1] = last(arr, target);
       for(int i = 0; i < res.length; i++){
          System.out.print(res[i]  + " ");
       }
      
    }
}