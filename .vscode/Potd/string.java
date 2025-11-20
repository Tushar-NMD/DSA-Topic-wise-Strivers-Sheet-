//package .vscode.Potd;

public class string {
    public static int finsamecoutit(String word){
        int ans = 0;
        char prev = word.charAt(0);
        for(int i = 1; i < word.length(); i++)
        {
          char c = word.charAt(i);
          if(c == prev)
          {
           ans++;
          }else{
            prev = c;
          }
        }
        return ans + 1;

    }

    public static void main(String args[]){
        String word = "abbcccc";
        System.out.println("The Final Ans is: "+finsamecoutit(word));

    }
}