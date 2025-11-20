public class LinearSearch {
    public static void main(String[] args) {
        int array[] = {10, 20, 30, 15, 100};//no need to be sorted
        int key = 15;
        boolean flag = false;
        for (int index = 0; index < array.length; index++)//0 1 2 3 4
         {
            if (key==array[index])//15==10 15==20 15==30 15==15
             {
                System.out.println("Element found at:"+index);//15
                flag=true;
                break;
            }
            
        }
        if (flag==false) 
        {
            System.out.println("key is not found");
        }
    }
}
