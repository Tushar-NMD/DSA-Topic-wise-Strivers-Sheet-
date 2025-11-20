//package .vscode.BitManiplntn;

public class Countoddoccring {
    public static int findoddoccurance(int arr[]){
        int count = 0;
        int ans = 0;
        for(int i = 0 ; i < arr.length; i++)
        {
        for(int j = i + 1; j < arr.length; j++)
        {
           if(arr[i] == arr[j])
           {
             count++;
           }
        }
        if(count % 2 == 1)
        {
            ans++;
        }
        }
        return ans;

    }
    public static void main(String args[]){
        int arr[] = {4,3,4,4,4,5,5};
         System.out.println(findoddoccurance(arr));
    }
    
}
