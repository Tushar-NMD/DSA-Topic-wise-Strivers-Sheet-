//package Arrays.java.Arr.java;
public class maxconsicutiveone {

    public static void main(String[] args) {
                                     //DRY RUN//
        int arr [] = {1,1,0,1,1,1};//3
        int count = 0;//0
        int max_count = 0;//0
        for(int i = 0; i<arr.length; i++){//0<6||1<6||2<6||3<6||4<6||5<6
           if (arr[i]==1) {//1==1||1==1||0!==1||1==1||1==1||1==1
            count++;//1 2 again count start from 1 2 3
             max_count = Math.max(count,max_count);//(1,0)=1||(2,0)=2||(2,0)=2||(0,2)=2||(2,2)=2||(2,3)=3
           }else{
            count = 0;//0
           }
           
        }
        System.out.println("Max consicutive one is:"+max_count);//3
    }
}


