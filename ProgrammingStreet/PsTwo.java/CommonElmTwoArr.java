//package ProgrammingStreet.PsTwo.java;

public class CommonElmTwoArr {
    public static void main(String[] args) {
        int arr1 [] = {1,2,3,4};
        int arr2 [] = {3,4,5,6};//     ||DRY RUN||
        for(int i = 0; i<arr1.length; i++)//0<4 || 1<4 || 2<4
        {
           for(int j = 0; j<arr2.length; j++)//0<4 1<4 2<4 3<5||0<4 1<4 2<4 3<4
           {                                //0<4 1<4 2<4 3<4
             if (arr1[i]==arr2[j])//1!==3 1!==4 1!==5 1!==6||2!==3 2!==4 2!==5 2!==6
             {                    //3==3 3!==4 3!==5 3!==6
                System.out.print(arr2[j] + " ");//3 Common Elements are:
             }
           }
        }
    }
    
}
