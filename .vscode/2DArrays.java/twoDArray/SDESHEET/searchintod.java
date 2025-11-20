public class searchintod {
    public static void main (String args[]){
        int matrix [][]  = {{1,3,5,7}, {10,11,16,20}, {23,30,34,36}};
        int target = 23;

        System.out.println("Target is finded  : " + searchintwod(matrix, target));
    }
    public static boolean searchintwod(int matrix[][],int target){
        //binary search
        int low = 0, row = matrix.length, col = matrix[0].length, high = row * col -1;
        while(low <= high)
        {
            int  mid = (low + high)/2;
            //it will find the shell no from 1D(index) to 2D matrix(shell)
            if(matrix[mid / col][mid % col] == target)
            {
              return true;
            }else if(matrix[mid / col][mid % col] > target)
            {
               high = mid - 1;
            }else
            {
               low = mid + 1;
            }
        }

        return false;

    }
    
}
