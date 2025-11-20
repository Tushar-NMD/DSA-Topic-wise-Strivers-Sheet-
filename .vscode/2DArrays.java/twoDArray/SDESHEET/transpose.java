public class transpose {
    public static void main(String args[]){
        int matrix[][] = {{1,2,3},{4,5,6},{7,8,9}};
        
        //create new empty arr of matrix of same size
        int arr[][] = new int[3][3];
        for(int i = 0; i<matrix.length; i++)
        {
        for(int j = 0; j<matrix[0].length; j++)
        {
            arr[i][j] = matrix[j][i];
        }
        }
        // This is only for iteration and place after all reaplacing in new arr matrix
        for(int i=0; i<matrix.length; i++)
        {
          for(int j=0; j<matrix[0].length; j++)
          {
            System.out.print(arr[i][j] + "  ");
          }
          System.out.println();
        }
    }
}
