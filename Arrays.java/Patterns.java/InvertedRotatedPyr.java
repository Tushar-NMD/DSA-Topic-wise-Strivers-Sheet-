//package Arrays.java.Patterns.java;
//           *
//         * *
//      * *  *
//     * * * *
public class InvertedRotatedPyr {
    public static void main(String[] args) {
        for(int i = 1; i<=4; i++){//1<=4
            for(int j = 1; j<=4-i; j++){//1<=3 2<=3 3<=3
                System.out.print(" ");//  
            }
            for(int s = 1; s<=i; s++){//1<=1 
                System.out.print("*");//   *
            }
            System.out.println();//nl
        }
    }
    
}
