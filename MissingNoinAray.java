public record MissingNoinAray() {
    public static void main(String[] args) {
        // Array should not be dublicate
        //Array no need to be in sorted
        //value should be in range
        int a[] = {1,2,3,4,6};
        //sum1 of element in array=1+2+3+4=16
        //sum2 of array=1+2+3+4+5+6=16
        //Missing no = sum1 - sum2 21-16
        int sum1 = 0;
        for (int i = 0; i < a.length; i++) {
            sum1 = sum1+a[i];
            
        }
        System.out.println(sum1);
        int sum2 = 0;
        for (int i = 1; i <= 6; i++) {
            sum2=sum2+i;//i array se nhi loop se lega
        }
        System.out.println(sum2);
        System.out.println("Missing no is:"+(sum2-sum1));
    }
}
           


            
       
