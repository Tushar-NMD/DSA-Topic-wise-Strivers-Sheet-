//package Mehodoverloading.java.Thread.java;

 class Parent {
    public void  show(){
        System.out.println("mai hu parent class");
       
    }

    
}
class child extends Parent{
    public void show(){
        System.out.println("child");
    }
}
class child2 extends Parent{
    public void show(){
        System.out.println("mai hu second child");
    }
}
public class test {
    public static void main(String[] args) {
        //child  obj= new child();
         //Parent obj2 = new Parent();
         child2 obj3 = new child2();
       // obj.show();
        //obj2.show();
        obj3.show();
    }

    
}
