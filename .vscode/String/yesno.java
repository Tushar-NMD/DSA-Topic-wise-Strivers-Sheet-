//package .vscode.String;

public class yesno {
    public static void main(String args[]){
        String first = "HI";
        String second = "HEY";
        String third = "EIHYH";

        System.out.println(finditisornot(first, second, third));
        
    }
    public static String finditisornot(String first, String second, String third){
         //first check the lenght of first two string 
         if(first.length() + second.length() != third.length()) return "NO";
         
             int arr[] = new int[26];
             for(char c : first.toCharArray())
             {
               arr[c - 'A']++;
             }
              for(char c : second.toCharArray())
             {
               arr[c - 'A']++;
             }
              for(char c : third.toCharArray())
             {
               arr[c - 'A']--;
             }

             for(int num : arr)
             {
                 if(num != 0)
                 {
                     return "NO";
                 }
             }
             return "YES";
         
    }
    
}
