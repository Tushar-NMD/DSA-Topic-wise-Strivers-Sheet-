//package .vscode.2DArrays.java;

public class multiplication {
    public static void main (String args[])
    {
        //simply create two matrix with values
        int a [][] = {{2,2,2},{2,2,2},{3,3,3}};
        int b[][] = {{1,1,1},{2,2,2},{3,3,3}};
        //create a third c empty matrix to store the all values
        //after the calculation 

        int c[][] = new int [3][3];

        for(int i=0; i<3; i++)
        {
          for(int j=0; j<3; j++)
          {
             c[i][j] = 0;

             for(int k=0; k<3; k++)
             {
                //this is the farmula for matrix multiplication
              c[i][j] = c[i][j] + a[i][k] * b[k][j];
             }
    //simply syso the value        c[0,0 0,1 0,2]
 //                                c[1,0 1,1 1,2]
                               //  c[2,0 2,1 2,2]
             System.out.print(c[i][j]+ " ");
          }
          //new line after completing the first row
          System.out.println();
         
        }
        
  }
}