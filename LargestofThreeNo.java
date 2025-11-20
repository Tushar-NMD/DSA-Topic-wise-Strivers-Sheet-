public class LargestofThreeNo {
    public static void main(String[] args) {
        int a = 90;//Input bhi le sakte ho 
        int b = 9;
        int c = 89;
        if (a>b && a>c) {//Logic1 a ur b if me compare kara do
            System.out.println(a);
            
        }
        else if (b>a && b>c) {//agar b aur a me se koi bada nhi hua to c hoga
            System.out.println(b);
        }
        else{
            System.out.println(c);
        }
        /*int largest1 = a>b?a : b;//Logic2 TeRnaray operator ka concept use hua hai
        int largest2 = c>largest1?c:largest1;
        System.out.println("Largest of three no Is:" +largest2);*/
    }
    
}
