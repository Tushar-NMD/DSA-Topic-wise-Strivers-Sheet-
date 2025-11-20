//package Arrays.java.Arr.ja
public class checkArrissort {

    public static void main(String[] args) {
        int arr[] = {1,2,3};
        for(int i= 0 ; i<arr.length; i++)//0<=5
        {
            if (arr[i]>arr[i-1]) //1>0
            {
                //System.out.println(arr[i]);
            }
            else{
                System.out.println("false");
            }

        }
        System.out.println("true");
    }
}
