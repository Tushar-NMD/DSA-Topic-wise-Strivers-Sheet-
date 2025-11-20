//package .vscode.BinarySearch;

public class singleelmnt {
    public static int findsinglelmnt(int arr[]){
        //play with the (even , odd) 
        int low = 1, high = arr.length - 2;
        while(low <= high)
        {
           int mid = (low + high)/2;
           //check for the current mid 
           if(arr[mid] != arr[mid + 1] && arr[mid] != arr[mid - 1] )
           {
              
            //if its single return it 
               return arr[mid];
           }
           //1: for the even index arr[mid] == arr[mid - 1] 
           //2: for the odd index arr[mid] == arr[mid + 1]
           if(arr[mid] % 2 == 1 && arr[mid] == arr[mid - 1]  || arr[mid] % 2 == 0 && arr[mid] == arr[mid + 1])
           {
              low = mid + 1;
           }else{
            high = mid - 1;
           }
        }
        //dummy return its not execute but the formility
        return -1;

    }
    public static void main(String arggs[]){
        int arr[] = {3,3,7,7,10,11,11};
        System.out.println("I am the single element : "+findsinglelmnt(arr));

    }
}
