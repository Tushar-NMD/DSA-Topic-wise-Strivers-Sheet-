//package .vscode.LeetcodeMedium1;

public class longestsubarrofones {
    public static int longestsubarraywithones(int arr[]){
           int count = 0;
           int ans = 0;
           int prev = -1;
           int curr = 0;
        for(int i = 0; i < arr.length; i++)
        {
          if(arr[i] == 1)
          {
              count++;
          }else{
            prev = i - prev - 1;
            curr = prev;
          }
          ans = Math.max(ans, count);
        }
        if(ans == arr.length) 
        {
           ans = ans - 1;
        }
        return ans;

    }
    public  static void main(String args[]){
        int arr[] = {1, 1, 1, 1};
       
        System.out.println("I am the element : "+ longestsubarraywithones(arr));

    }
    
}
