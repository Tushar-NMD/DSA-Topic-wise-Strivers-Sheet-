public class InsertionSort {

    public static void insertionSort(int arr[]){
        int n = arr.length;
        for(int i = 0; i<=n-1; i++){
             int j = i;
             while (j>0 && arr[j-1]>arr[j]) {
                int temp = arr[j-1];
                arr[j-1] = arr[j];
                arr[j] = temp;
                j--;
             }
             
        }

    }
    public static void printArr(int arr[]){
        for(int  i =0; i<arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = {9,13,5,2,6,1};
        
        insertionSort(arr);
        printArr(arr);
        
    }
}
