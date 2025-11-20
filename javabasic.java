public class javabasic{
    public static void main(String args[]){
        System.out.print("Hello world\n");
        System.out.print("Hello world\n");
        System.out.print("Hello world\n");

        int arr [] = {1 , 2 ,5};

        for(int i=0; i<arr.length; i++)
        {
           if(arr[i] == 2)
           {
            
              System.out.println(arr[i -1]);
           }
        }
        int a =5, b=6;
        if(a < b)
        {
          System.out.println("Yes");
        }
        
        
    }
}