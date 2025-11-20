//package Arrays.java.Arr.java.JavaCollection.java.String.java;

public class score {
    public static void main (String args[]){
        String s = "hello";
        System.out.println(scoreofadjcent(s));

    }
    public static int scoreofadjcent(String s){
        //sum of all adjecent character difference
        int score =0;
        for(int i=0; i<s.length() -1; i++)
        {
            //ASCII value of character is writing also like this
           score = score + Math.abs(s.charAt(i) - s.charAt(i + 1));
        }
         return score;
    }
    
}
