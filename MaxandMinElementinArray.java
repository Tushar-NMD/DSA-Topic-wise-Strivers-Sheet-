public class MaxandMinElementinArray {
    public static void main(String[] args) {
        int array[] = {50, 100, 400, 20, 600};
        int max=array[0];//0th index ko max lena hai
        for (int i = 0; i < array.length; i++) {//0 1 2 3 4
            if (array[i]>max) {//50>50 100>50 400>100 20>400 600>400
                max=array[i];//100 400 600
                
            }
            
        }
        System.out.println(max);//600
    }
}
