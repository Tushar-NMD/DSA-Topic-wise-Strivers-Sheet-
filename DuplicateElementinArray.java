public class DuplicateElementinArray {
    public static void main(String[] args) {
        String array[]={"java", "c++", "c", "python", "java"};
        boolean flag = false;//false beacause let kiya hai boolean hai beta
        for (int i = 0; i < array.length; i++)//0
         {
            for(int j = i+1; j<array.length; j++)//i=0;0+1=1 1+1=2 2+1=3 3+1=4 i=1toi=3
            {
                if (array[i]==array[j])//java==c++ java==c java==python java==java
                 {
                    System.out.println("Duplicate element is:"+array[i]);//java
                    flag=true;
                }
            }
        }
        if (flag==false)
         {
            System.out.println("Duplicate element is not found");
        }
    }
}
            


            
            
        

        
            
        
            
            
        

