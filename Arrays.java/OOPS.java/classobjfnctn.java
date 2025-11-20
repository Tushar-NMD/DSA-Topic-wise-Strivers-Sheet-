//package Arrays.java.OOPS.java;

public class classobjfnctn {
    public static void main(String[] args) {
        Tushar t1 = new Tushar();
        t1.engineering("BtechIT");
        System.out.println(t1.student);
        t1.mybirthday(10);
        System.out.println(t1.birthday);

           t1.mybirthday(12);
           System.out.println(t1.birthday);
    }
    
}
class Tushar{
   String student;
   int marks;
   int birthday;

  

       void engineering(String btechstudent){
              student = btechstudent;
       }

       void marks(int marks ,int phy, int chem, int math){
           marks = (phy+chem+math)/3;
       }

       void mybirthday(int month){

                 birthday = 10 ;
       }


}



