//package .vscode.String;
public class Anagram {
    public static boolean check(String s, String t){
       //create the array to store the all character we have 
        int arr[]= new int[26];
        for(int i=0; i<s.length(); i++)
        {
            //here we are increasing the frequncy of each character
           arr[s.charAt(i)-'a']++;
        }
        for(int i=0; i<t.length(); i++)
        {
            //here we are reducing th character of every character
           arr[t.charAt(i)-'a']--;
           //if its less than zero then it must be out of frequncy 
           if(arr[t.charAt(i)-'a']<0)
           {
                return false;
           }
        }
        return true;
    }
    public static void main(String args[]){
        String s = "rat";
        String t = "car";
        System.out.print(check(s, t));

    }
    
}
