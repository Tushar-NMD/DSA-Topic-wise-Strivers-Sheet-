public class RevArr {
    //public static void reverse(int number[]){
    public static void main(String[] args) {
        int arr[] = {1,2,3,4};
       
     int first = 0,last= arr.length-1;

     while (first<last) {//0<3||1<2||2!<1
        int temp = arr[last];//4||3
        arr[last]=arr[first];//1||2
        arr[first]=temp;//4||3
        first++;//1||2
        last--;//2||1
        for(int i=0; i<arr.length-1; i++){//0<3 1<3 2<3 3<3
            System.out.print(arr[i]+" ");//1 2 3 4
          }
          System.out.println();//
      }
    }
}

    // }
//}
   // public static void main(String[] args) {
       // int number[] = {1,2,3,4};
        //reverse(number);
        //for(int i=0; i<number.length-1; i++){
        //  System.out.print(number[i]+" ");
       // }
       // System.out.println();
   // }

    
//}
