public class EvenOddfromArray {
    public static void main(String[] args) {
        int array[] = {1, 2, 3, 4, 5, 6};
        System.out.println("Even no in array is:");
        for (int i = 0; i < array.length; i++) {
            if (array[i]%2==0) {
                System.out.println(array[i]);
            }
            
        }
        System.out.println("Odd number in array is..");
        for (int i = 0; i < array.length; i++) {
            if (array[i]%2!=0) {
                System.out.println(array[i]);
                
            }
        }

    }
}

                
           