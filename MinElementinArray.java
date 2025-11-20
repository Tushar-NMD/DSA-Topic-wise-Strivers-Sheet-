public class MinElementinArray {
    public static void main(String[] args) {
        int array[] = {8, 89, 80, 1};
        int min=array[0];//min index 0 ko lena hai
        for (int index = 0; index < array.length; index++) {//0 1 2 3
            if (min>array[index]) {//8>8 8>89 8>80 8>1
                min=array[index];//1
                
            }
        }
        System.out.println(min);//1
    }
}
