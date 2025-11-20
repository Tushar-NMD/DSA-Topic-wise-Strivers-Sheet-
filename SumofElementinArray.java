public class SumofElementinArray {
    public static void main(String[] args) {
        int a[] = {5, 2, 9, 9, 6};
       int sum = 0;
       for (int index = 0; index <= a.length-1; index++) {//0 1 2 3 4 a.length-1=4 
        sum=sum+a[index];//0+5=5 5+2=7 7+9=16 16+9=25 25+6=31 Total 31
        
       }
       System.out.println(sum);//31
    }
}
