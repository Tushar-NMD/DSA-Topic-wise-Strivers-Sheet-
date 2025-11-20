//package Arrays.java.Patterns.java;
//Diamond Pattern

public class Diamond {
    public static void main(String [] args){
           //1st half//
        for(int i = 1; i<=4; i++)//1<=4 ||2<=4||3<=4|| 4<=4
        {
            //Space
          for(int j = 1; j<=4-i; j++)//1<=3 to 3<=3||1<=2 2<=2
          {
            System.out.print(" ");//3spaces||2spaces||1spaces||0spaces
          }
          //Stars
          for(int s =1; s<=(2*i-1); s++)//1<=1||1<=3to3<=3||1<=5to5<=5||1<=7to7<=7
          {
            System.out.print("*");//1star||3star||5star||7star
          }//new line
          System.out.println();//new line
        }
            //2nd half//
        for(int i = 4; i>=1; i--)//4>=1||3>=1||2>=1||1>=1
        {
          for(int j = 1; j<=4-i; j++)//1!<=0||1<=1||1<=2 2<=2
          {
            System.out.print(" ");//0spaces||1spaces||2space
          }
          //Stars
          for(int s =1; s<=(2*i-1); s++)//1<=7to7<=7||1<=5to5<=5
          {
            System.out.print("*");//7star||5star
          }
           System.out.println();//new line
        }
       
        
    }
    
}
