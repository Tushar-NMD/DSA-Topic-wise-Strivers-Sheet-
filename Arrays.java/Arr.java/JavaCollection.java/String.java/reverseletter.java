//package Arrays.java.Arr.java.JavaCollection.java.String.java;

public class reverseletter {
    public static void main(String[] args) {
        String s = "ab-cd";

        System.out.println(reverseletter(s));


    }
    public static String reverseletter(String s)
    {
        char arr[] = s.toCharArray();
      int i =0;
      int j =s.length()-1;

      while (i < j) 
      {
        if (!Character.isLetter(arr[i])) 
        {
            i++;
        }else  if (!Character.isLetter(arr[j])) 
        {
            j--;
        }else{
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
      }
      return new String(arr);
    }
    
}
