//package .vscode.Stack.java.Slidingwindow.java;

public class maxsubstrng {
    public static void main (String args[]){
        String s = "abcabc";
        //your work is to return the maximum no of substring thats are containg at least a ,b and c

        System.out.println("Maximum substring are : "  + maxsubstring(s));
    }

    public static int maxsubstring(String s){
            int left = 0;
            int ans = 0;
        int abc[] = new int[3];

        for(int right= 0; right< s.length(); right++)
        {
            //expanding the window 
          abc[s.charAt(right) - 'a']++;

          while(abc[0] >= 1 && abc[1] >= 1 && abc[2] >= 1)
          {
            //**minus total length - current hoga
              ans = ans + (s.length() - right);
              //shirinking the window
              abc[s.charAt(left) - 'a']--;
              left++;
          }
        }
        return ans;

    } 
    
}
