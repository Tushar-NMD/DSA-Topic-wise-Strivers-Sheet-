public class minrecolors {
    //Write the algorith for this 
    public static int findnoofwhitetoblack(String block, int k){
       int answer = Integer.MAX_VALUE;
        for(int i=0; i<=block.length()-k; i++) {
            int whites = 0;
            for(int j=i; j<i+k; j++) {
                if(block.charAt(j) == 'W') {
                    whites++;
                }
            }
            answer = Math.min(answer, whites);
        }
        return answer;
    } 
    public static void main(String args[]){
        String block = "WBBWWBBWBW";
        int k = 7;
   System.out.println(findnoofwhitetoblack(block, k));
    }
}