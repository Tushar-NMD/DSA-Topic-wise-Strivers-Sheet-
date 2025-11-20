public class swap {
    public static void main(String args[]){
        int arr[] = {1,2,3,4,5};
        int i= 0, j= arr.length -1;

        int temp = arr[i];
           arr[i] = arr[j];
           arr[j] = temp;
           for(int elm : arr)
           {
            System.out.print(elm + " ");
           }   
    }   
}
