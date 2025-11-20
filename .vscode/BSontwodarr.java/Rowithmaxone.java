//package .vscode.BSontwodarr.java;
public class Rowithmaxone {
    public static int findmaxonewithrow(int matrix[][]){
        int count = 0;
        int maxi = -1;
        int ans = 0;
        for(int i = 0; i < matrix.length; i++)
        {
        for(int j = 0; j < matrix[0].length; j++)
        {
           if(matrix[i][j] == 0)
           {
             count++;
           }
        }
        maxi = Math.max(count, maxi);
        ans = i;
        count = 0;
        }
           return maxi ;

    }
    public static void main(String args[]){
        int matrix[][] = {{0,1,1,1},{0,0,1,1},{1,1,1,1},{0,0,0,0}};
        System.out.print(findmaxonewithrow(matrix));
    }
    
}
