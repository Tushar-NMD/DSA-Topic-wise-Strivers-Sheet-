//package Arrays.java.Arr.java;

public class upperbound {
    public static void main(String[] args) {
        int arr[] = {2,3,6,7,8,8,11,11,11,12};
        int low = 0, high = arr.length-1, target = 11, ans = -1;
        while (low<=high)//0<=9||5<=9||8<=9||9<=9
         {
            int mid = (low+high)/2;//0+9/2=4||7||8||9
            if (arr[mid]>target)//8!>11 ||11!>11||11!>11||12>11
            {
                ans = mid;//9
                high = mid-1;//8

            }
            else
            {
               low = mid+1;//4+1=5||8||9
            }
        }
        System.out.println("Target is at Index:" +ans);
    }
    
}
