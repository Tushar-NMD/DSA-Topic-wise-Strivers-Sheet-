public class count {
    public static void main(String[] args) {
      int   num = 9987;//input bhi le sakte ho
         int count = 0;//HAMESHA COUNT ZERO SE HEE START HOGA
        while (num != 0) {//CONDTN CHECK KARO Logic1: not equal and num > 0 bhi true hoga
            num = num / 10;//TEN SE DIVIDE HONE KE BAAD SEPRATE HO JATA HAI
            count++;//no count hoga har baar
            
        }
        System.out.println(count);
    } 
    
}
