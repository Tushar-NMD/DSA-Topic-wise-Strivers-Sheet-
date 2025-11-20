//package Arrays.java;

public class SecLarelmnt {
    public static void main(String[] args) {
        int arr[] = {10,10};
        int largest = arr[0];
        for (int i = 0; i<arr.length; i++)
        {
            if (arr[i]>largest) 
            {
                largest = arr[i];
            }
            
        }
        //System.out.println(largest);
        int sl = -1;
        for(int i = 0; i<arr.length; i++)
        {
          if (arr[i]>sl && arr[i]!=largest) {
            sl= arr[i];
          }
        }
        System.out.println("Second largest is:"+sl);
    }
    
}
