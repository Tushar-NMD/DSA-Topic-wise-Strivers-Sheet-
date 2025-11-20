//package Arrays.java.Arr.java;

public class MoveallZerotoend {
    public static void main(String[] args) {
        int nums[] = {0,1,3,0,12,4};
        int count = 0;
        for(int i =0 ; i<nums.length; i++)
        {
            if(nums[i]!=0)//
            {
              int temp = nums[i];//1||3||4
             nums[i] = nums[count];//nums[1]=0
             //nums[3]=1||nums[4]=12
              nums[count]= temp;//nums[0]=1
              //nums[1]=3||nums[2]=12||1 3 12
              count++;//1 2 3
            }
        }
       for(int j = 0; j<nums.length; j++){//0<5 1<5 2<5 3<5 4<5
            System.out.print(nums[j]+" ");//nums[0]=1 nums[1]=3 nums[2]=12
       }
    }
}
