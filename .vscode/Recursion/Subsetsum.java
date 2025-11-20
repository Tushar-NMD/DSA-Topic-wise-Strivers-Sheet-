//package .vscode.Recursion;

public class Subsetsum {
    public static int findsubsetsum(int sum, int arr[]){
        int ans = 0;
        int n = arr.length;
        for(int i = 0; i <n ; i++)
        {
             for(int j = i + 1; j < arr.length; j++)
             {
                 if(arr[i] + arr[j] == sum)
                 {
                      ans++;
                 }
             }
        }
        return ans;

    }
    public static void main(String args[]){
        int sum = 4;
        int arr[] = {1, 2, 3};
          System.out.println(findsubsetsum(sum, arr));
    }  
}
