public class ToCountEvrnandOddDgts {
    public static void main(String[] args){
        int num = 2222;
        int even_num  = 0;
        int odd_num = 0;
        while (num > 0) {//2222 True 222 22 2
            int rem = num%10; //rem 2 2 2 2
            num = num/10;//222 22 2 0
            if (rem%2 ==0) {//0 0 0 0
                even_num++;//+1+1+1 = 4
                
            }
            else{
                odd_num++;
            }
            
            
        }
        System.out.println("even num is:" +even_num);//4
        System.out.println("odd num is:" +odd_num);//0
    }
}
