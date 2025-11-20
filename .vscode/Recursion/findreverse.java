//package .vscode.Recursion;
public class findreverse {
    public static void reverserecursion(int arr[],int start, int end){
       
       //base case
        if(start >= end) return;

        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        //call the function 
        reverserecursion(arr, start + 1, end - 1);

    }
    public static void main(String args[]){
        int arr[] = {1,2,3,4,5};
        reverserecursion(arr, 0, arr.length - 1);
        for(int num : arr)
        {
           System.out.print(num + " ");
        }

    }
    
}
