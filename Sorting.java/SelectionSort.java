public class SelectionSort {
    
    public static void main(String[] args) {
        
    
        int arr [] = {1,2,1,8,7,6};//{13,46,24,52,20,9};//{1,5,9,7,3};
        int n = arr.length;//5
       
        for(int i = 0; i<=n-2; i++)//0<3||1<3
        
        {
          int  mini = i;//0||1
            for(int j = i; j<=n-1; j++)//0<=4 1<=4 2<=4 3<=4 4<=4||0<=4||1<=4 2<=4 3<=4 4<=4
            
            {
                if (arr[j]<arr[mini]) {//1!<1 5!<1 9!<1 7!<1 3!<1||5!<5 9!<5 7!<5 3<5
                    mini = j;//1 3
                }
            }

            int temp = arr[mini];// 1 3
            arr[mini] = arr[i];//1 5
            arr[i] = temp;//1 3
            
            //System.out.print(arr[i]+" ");//1 3
            
        }
        System.out.println("Sorted Array is:");
        for(int i= 0; i<=n-1; i++){
           
            System.out.print(arr[i]+" ");
        }
    }
        
}      


    

