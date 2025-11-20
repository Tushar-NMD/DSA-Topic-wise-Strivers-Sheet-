//package Arrays.java.Patterns.java;
//             * * * * *
//           *       *
//        *       *
//     *       *
//  *  * * *  *

public class HollowRectangle {
    public static void main (String [] args){
          //ROW//                  Dry Run
        for (int i = 1; i<=5; i++)//1<=5 ||2<=5
        {
               //Space//
            for(int j = 1; j<=(5-i); j++)//1<=4 to 4<=4||1<=3 to 3<=3
            {
               System.out.print(" ");//4spaces||3spaces
            }
                //Star//
            for(int j = 1; j<=5; j++)//1<=5 to 5<=5same condition for i=1toi==5
            {
               if (i==1||i==5||j==1||j==5)//i:1==1in 1st itrtni=1for1to5||j:1==1 
               {
                System.out.print("*");//4space& 5Star||3spac&1star gap of 3then 1star 
               }else{
                System.out.print(" ");//3 gap between star
               }
               
            }
            System.out.println();//new line
        }
    }
    
}
