//package .vscode.2DArrays.java.oops.java;

public class oop {
public static void main(String[] args) {
    Pen p1 = new Pen();//created a pen object
    p1.setcolor("blue");
    System.out.println(p1.getcolor());
    p1.setTip(5);
    System.out.println(p1.getTip());
    p1.setcolor("yellow");//scolor = "yellow";
    System.out.print(p1.getcolor()); 

   

     }
    
}
/*class BankAccount{
   public  String username;
   private String password;
   public  void setpassword(String pwd){
    password =pwd;

   }
}*/
class Pen{
    //property  
   private String color;
    private int tip;

    String getcolor(){
        return this.color;

    }

    int getTip(){
        return this.tip;
    }
    void setcolor(String newcolor){
              this.color = newcolor;
    }
    void setTip(int newTip){
         this.tip = newTip;
    }
   /* class student {
        String name;
        int age;
        float percentage ;

        void calcpercentage(int phy, int chem, int math){
               percentage = (phy + chem + math)/3;;
        }*/
    
}
