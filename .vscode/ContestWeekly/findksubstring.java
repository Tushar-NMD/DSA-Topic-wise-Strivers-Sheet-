//package .vscode.ContestWeekly;

public class findksubstring {
    public static boolean findfrqwithk(String s, int k){
        int frequncy = 0;
        char arr[] = s.toCharArray();
        for(int i = 0; i < arr.length; i++)
        {
           if(arr[i] == 'a' ||arr[i] == 'b')
           {
               frequncy++;
           }
           if(frequncy == k)
           {
             return true;
           }
        }
        return false;

    }
    public static void main(String[] args) {
        String s = "aaabaaa";
        int k = 3;

      System.out.println(findfrqwithk(s, k));
        
    }
    
}
