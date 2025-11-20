//package Arrays.java.Arr.java.JavaCollection.java.String.java;

public class vovlchrctr {
    public static void main(String[] args) {
        int  left = 0;
        int right= 4;

        String [] words= {"aei","aiu","i","o","nhf" };
       // vovlchr(words, left, right)
        System.out.print("NO of vovels are in Words are:"+vovlchr(words, left, right));
    }

        public static int  vovlchr(String[] words , int left, int right )
        {
            int count =0;
             for(int i=left; i<=right; i++)
             {
               int  s = words[i].charAt(0);
              int   e = words[i].charAt(words[i].length()-1);

                if(s == 'a'||s=='e'||s=='i'||s=='o'||s=='u')
                {
                  if(e=='a'||e=='e'||e=='i'||e=='o'||e=='u')
                  {
                    count++;
                  }
                }
             }
             return count;
        }
    
    
}
