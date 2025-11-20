//package .vscode.BinarySearch;

public class peakelement {
    public static int peakelementinarr(int arr[]){
        
        //play with the index 1 and 2nd last from the end
       int low = 1 , high = arr.length - 2;
       while(low <= high )
       {
          //step 1 : check the mid 
          int mid  = (low + high)/2;
          if(arr[mid] > arr[mid - 1] && arr[mid] > arr[mid + 1])
          {
              return mid;
              //step 2 : if mid is not check the the mid is greater or smaller
          }else if(arr[mid] > arr[mid + 1])
          {
               high = mid - 1;
          }else {
            low = mid + 1;
          }         
       }   
       //dummy return type      
       return -1;
    }
    public static void main(String args[]){
          int arr[] = {0,1,2,3,4,1};
          System.out.println("I am the peak element : " + peakelementinarr(arr));
    }    
}
