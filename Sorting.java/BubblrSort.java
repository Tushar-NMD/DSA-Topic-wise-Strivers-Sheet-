public class BubblrSort {
    public static void BubblrSort(int arr[]){
       // int arr[] = {13, 46, 24, 52, 20, 9};

        int n = arr.length;
        for(int i = n - 1; i>=0; i--)//5
        {
            for(int j = 0; j<=i-1; j++ )//0<=4 1<=4 2<=4 3<=4 4<=4
            {
                if (arr[j]>arr[j+1])//13!>46 46>24 24!>52 52>20 20>9
                {
                    //Swap//
                    int temp = arr[j+1];//24 20 9
                    arr[j+1] = arr[j];//46 52 20
                    arr[j] = temp;//46 20 9
                   
                }
                
            }
            
        }
    }
    public static void printArr(int arr[]){
        System.out.println("Push max elment to last:");
        for(int i = 0; i<arr.length; i++)//0<6
        {

            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
        
       
        
    
    public static void main(String[] args) {
        int arr[] = {13,46,24,52,20,9};
        BubblrSort(arr);
        printArr(arr);
    }
}
