//package Arrays.java.Arr.java;

public class RotateArr {
    public static void main(String[] args) {
        int a [] = {1,2,3,4,5,6,7};//rotate by 3 place
        // After rotate by k = 3 from right
        //{5,6,7,1,2,3,4}
        int k = 3;
     // int[] a = new int[arr.length];
      for(int i = 0; i<k; i++)//0<3 1<3 2<3 
      {
             a[i] = a[a.length-1+i];//5 6 7 //indx 0 1 2 

      }
      int j =0 ;//0
      for(int i =k ; k<a.length; i++ ){//3<7
              a[i] = a[j];// 1 2 3 4//indx 3 4 5 6
      }
       for(int i =0 ; i<a.length; i++){
        a[i] = a[i];
       
       }
      
       
    }
    
}
