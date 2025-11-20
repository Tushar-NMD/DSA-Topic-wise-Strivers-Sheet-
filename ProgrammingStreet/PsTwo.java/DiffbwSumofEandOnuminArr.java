//package ProgrammingStreet.PsTwo.java;

public class DiffbwSumofEandOnuminArr {
    public static void main(String[] args) {
        int arr [] = {1,2,3,4,5,6};
        int sum1=0,sum2=0, sum3;
        for(int i = 0; i<arr.length; i++)//0<6 1<6 2<6 3<6 4<6 5<6
        {
          if (arr[i]%2==0)//1%2!==0 2%==0 3%2!==0 6%2==0 4%2==0 5%2!==0
          {
            sum1 = sum1 + arr[i];//0+2=2||2+4=6||6+6=12
          }else{
            sum2 = sum2 + arr[i];//0+1=1||1+3=4||4+5=9
          }
          
        }
        System.out.print("Diff b/w sum of odd and even is= ");//copy
        System.out.println(sum1-sum2);//12-9=3
        
       
    }
    
}
