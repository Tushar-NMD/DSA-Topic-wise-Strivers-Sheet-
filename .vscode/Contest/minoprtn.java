//package .vscode.Contest;

public class minoprtn {
    public static int findopritn(int nums[]){
        int count = 0;
        if(nums[0] > nums[1])
        {
           for(int i = 1; i < nums.length; i++)
           {
              count++;
           }
        }else{
            return count;
        }

        return count - 1;
    }
    public static  void main(String args[]){
        int nums[] = {1, 2, 2};
    System.out.println(findopritn(nums));
    }
    
}
