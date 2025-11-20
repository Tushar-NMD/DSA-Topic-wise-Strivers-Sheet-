/*public class sum  {
    public static void main(String args[]){
        int a = 70;
        int b = 89;
        int sum = a + b;
        System.out.println(sum);
    }
    
}*/
public class javabasic{
public static void main(String[] args) {  
  
    //Initialize array  
    int [] arr = new int [] {25, 11, 7, 75, 56};  
    //Initialize max with first element of array.  
    int largest = arr[0];  
    //Loop through the array  
    for (int i = 0; i < arr.length; i++) {  
        //Compare elements of array with max  
       if(arr[i] > largest)  
           largest = arr[i];  
    }  
    System.out.println("Largest element present in given array: " + largest);  
}  
}

