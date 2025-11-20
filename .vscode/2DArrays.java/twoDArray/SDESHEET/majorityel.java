public class majorityel {
    public static void main (String angs[]){

        int nums [] = {2,2,1,1,1,2,2};
        System.out.println("Majority element is  :" + mojrityelemnt(nums));
        
    }
    public static int mojrityelemnt(int nums[]){
        int n = nums.length;
        int ans = 0;
        for(int i=0; i<nums.length; i++)
        {
           int count = 0;
           for(int j = 0; j<nums.length; j++)
           {
              if (nums[i] == nums[j]) 
              {
                 count++;
              }
           }
           if(count > n/2)
           {
             ans = nums[i];
           }
        }
            return ans;
    }
    
}
