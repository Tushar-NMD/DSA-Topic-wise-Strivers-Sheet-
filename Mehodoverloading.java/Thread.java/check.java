//package Mehodoverloading.java.Thread.java;
class A extends Thread{
    public void run()
    {
          for(int i=0; i<=5; i++)
          {
             System.out.println("TUSHAR");
             //Thread.sleep(1000);
          }
    }
}
class B extends Thread{
    public void run(){
        for(int i =0; i<=5; i++)
        {
           if(i == 2)
           {
            System.out.println("Stop at two");
           }
        }
    }
}
public class check {

    public static void main(String[] args) {
        A t = new A();
        B v = new B();
        t.start();
        v.start();
        
        
    }
}
