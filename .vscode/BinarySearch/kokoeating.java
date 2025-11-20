public class kokoeating {
    public static int findmaxi(int arr[]){
        //step: 1 find the maxi
        int maxi = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++)
        {
            maxi = Math.max(arr[i], maxi);
        } 
        return maxi;
    }
    //step: 2 find the total hour
    public static int findtotalh(int arr[], int mid){
        int totalH = 0;
          for(int i = 0; i < arr.length; i++)
          {
           
           totalH +=  Math.ceil((double)(arr[i]) / (double)(mid));
          }
         return totalH;
    }
    //step: 3 find apply the binaryseach
    public static int finalres(int arr[], int h){
        int low = 0, high = findmaxi(arr);
         
        while(low <= high)
        {
          int mid = (low + high)/2;
          int totalH = findtotalh(arr, mid);
          if(totalH <= h)
          {
          
             high = mid - 1;
          }else{
            low = mid + 1;
          }
        }
            return low;
    }
    public static void main(String args[]){
        int arr[] = {7, 15, 6, 3};
        int h= 8;
        System.out.println("koko is eating  " + finalres(arr, h) + " banana / hr");
    }
}