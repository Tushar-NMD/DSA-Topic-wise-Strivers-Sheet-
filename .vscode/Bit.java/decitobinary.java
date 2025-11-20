import java.util.Scanner;

public class decitobinary {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any no:");

        int n= sc.nextInt();

        int index=0;
        int arr[]= new int [10];
        
        while (n>0) //13>0||6>0||3>0||1>0
        {
            arr[index]= n%2;//13%2=1||6%2=0||3%2=1||1%2=
            index++;//{1011}
            n= n/2;//13/2=6||6/2=3||3/2=1||1/2=0
        }
        System.out.println("Binary no is: ");
        for(int i=index-1; i>=0;i--)//1101
        {
            System.out.print(arr[i]);
        }
    }
}