//package Arrays.java.Arr.java;

public class reversearr {
    //
    //public static void main(String[] args) {
    public static void rev(int arr[]){
        //int arr[] = {1,3,5,7};
        int first = 0, last=arr.length-1;
        while (first<last) {
            int temp = arr[last];
            arr[last] = arr[first];
            arr[first] = temp;
            first++;
            last--;
        }    
    }
    public static void main(String[] args) {
        int arr[] = {1,3,5,7};
         rev(arr);
        for(int i = 0; i<arr.length; i++){
         System.out.print(arr[i]+" ");
        }
    }
    
}
