//package .vscode.BSontwodarr.java;
public class searchintwodarr {
    public static boolean searchintodamatrix(int matrix[][], int target){
        //to apply binary search we need low and high
        int row = matrix.length,  col = matrix[0].length;
        int n = row * col - 1;//that is the last element

        int low = 0, high = n;
        while(low <= high)
        {
           int mid = (low + high)/2;
           if(matrix[mid/col][mid%col] == target)
           {
              return true;
           }else if(matrix[mid/col][mid%col] > target)
           {
                high = mid - 1;
           }else{
            low = mid + 1;
           }
        }
            return false;

    }
    public static void main(String args[]){
        int matrix[][] = {{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24},{18,21,23,26,30}};
        int target = 5;
        System.out.println(searchintodamatrix(matrix, target));
    }   
}
