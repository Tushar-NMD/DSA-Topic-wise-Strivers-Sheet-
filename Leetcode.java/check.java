public class check {

    public static int find(int nums[]){
        int low = 0, high = nums.length - 1;

        while(low < high)
        {
          int mid = (low + high) / 2;
          if(nums[mid] > nums[mid + 1])
          {
           high = mid;
          }else{
            low = mid + 1;
          }
        }
        return nums[low];//get that element

    }

    public static void main(String args[]){

        int nums[] = {1, 2, 3, 5, 6, 4};
        System.out.print(find(nums));


    }
}