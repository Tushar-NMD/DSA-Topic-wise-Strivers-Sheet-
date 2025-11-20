public class binarytodeci {

    public static void main (String [] args){
        int n=1101;
        int t=n, i=0, d=0;

        while (n>0) //1101>0||110>0||11>0||1>0
        {
           int ld= n%10;//1101%10=1||110%10=0||11%10=1||1%10=1
           n= n/10;//1101/10=110||110/10=11||11/10=1||1/10=0
           d= d + ld*(int)Math.pow(2,i);//0+1*(2,0)=1||1+0*(2,1)=2||2+1*(2,2)=12||k
           i++;//1 2 3

        }
        System.out.println("Decimal no is = " + d);

    }
}