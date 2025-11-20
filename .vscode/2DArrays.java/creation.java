import java.util.Scanner;

public class creation {
    //must be square matrix
    public static int diagonalsum(int [][] arr){
        int sum=0;
        
        int n = arr.length;
        for(int i=0; i<n; i++){
         sum +=  arr[i][i];
         sum += arr[i][n-1-i];
        }
        if (n % 2!=0) {
            sum = sum - arr[n/2][n/2];
        }
        return sum;

        

    }
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of rows:");
        //row=3
        int row = sc.nextInt();
        


        System.out.println("Enter no of col:");
        //col = 3
        int col = sc.nextInt();
       
        //creation 2d array

        int arr[][]= new int[row][col];
        System.out.println("Enter the matrix data");
         
        //0<3
        for(int i=0; i<row ; i++){
            //0<3
            for(int j= 0; j<col; j++){
              arr[i][j] = sc.nextInt();
            }

        }
        for(int i=0; i<row ; i++){
            
            for(int j= 0; j<col; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        //call and print the diagonal sum
        System.out.println(diagonalsum(arr));
       
        
    }
}