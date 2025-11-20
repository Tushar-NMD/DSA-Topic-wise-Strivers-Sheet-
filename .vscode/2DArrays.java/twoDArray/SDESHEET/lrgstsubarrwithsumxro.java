//package .vscode.2DArrays.java.twoDArray.SDESHEET;

public class lrgstsubarrwithsumxro {
    public static void main(String args[]){
        int arr[] = {15, -2, 2, -8, 1, 7, 10, 23};
           
        System.out.println(largestsumsubarraywithzero(arr));

    }
    public static int largestsumsubarraywithzero(int arr[]){
        int max = 0;
        for(int i = 0; i<arr.length; i++)
        {
            int sum = 0;
         for(int j = i; j<arr.length; j++)
         {
           sum = sum + arr[j];
           if(sum == 0)
           {
            max = Math.max(max , j - i + 1);
           }
         }
        }
            return max;
    }
    
}
