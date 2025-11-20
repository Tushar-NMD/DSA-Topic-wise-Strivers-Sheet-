//package .vscode.String;
public class sumofallbeauty {
     //step2: play with maxi
    public static int findmaxi(int fq[]){
        int maxi = 0;
        for(int i = 0; i < 26; i++)
        {
              maxi = Math.max(maxi, fq[i]);
        }
        return maxi;
    }
    public static int findmini(int fq[]){
        //step3: play with min
        int mini = Integer.MAX_VALUE;
        for(int i = 0; i < 26; i++)
        {
         if(fq[i] != 0)
         {
           mini = Math.min(mini, fq[i]);
         }
        } 
        return mini;
    }
    public static int findthesumofbeutysubstring(String s){
        //step1: find the all substring
        int sum = 0;
        for(int i = 0; i < s.length(); i++)
        {
          int fq[] = new int[26];
          for(int j = i; j < s.length(); j++)
          {
            fq[s.charAt(j) - 'a']++;
            int beauty = findmaxi(fq) - findmini(fq);
             sum = sum + beauty;
          }
        }
        return sum;
        //step3: play with min
    }
    public static void main(String args[]){
        String s = "aabcbaa";
       
        System.out.println(findthesumofbeutysubstring(s));

    }
    
}
