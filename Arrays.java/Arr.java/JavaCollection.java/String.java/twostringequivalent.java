//package Arrays.java.Arr.java.JavaCollection.java.String.java;

public class twostringequivalent {
    public static void main (String args[]){

        String word1 = "abcc";
        String word2 = "abcc";
        System.out.println(checkequivalent(word1, word2));
    }
        public static boolean checkequivalent(String word1, String word2){
              //Take arr 26 which is fix in array
        int arr[] = new int [26];
        //iterate in word1
        for(int i=0; i<word1.length(); i++)
        {
        //check array of 26 where it lies after subtracting via ASCII value 
           arr[word1.charAt(i) - 'a']++;
           arr[word2.charAt(i) - 'a']--;
        }
        //Iterate in array which store the coun how many times appears
        for(int i=0; i<26; i++)
        {
            //check if count is greater than three than false 
            if(Math.abs(arr[i]) > 3) return false;
        }
        //At the end of the day return true
        return true;
        
        
    }
    
}
