//package .vscode.2DArrays.java.oops.java;

public class inhert {
    public static void main (String args[]){
        //extends class wale ko object me likhna hai 
        //Fish shark = new Fish();
        //simply call the method as you want
       // shark.eat();
        //shark.breathe();
       // shark .swim();
     

    //multiple inheritence
       Dog dobby  = new Dog();
       dobby.eat();
       dobby.legs =4;
       System.out.println(dobby.legs);

    }
 
    
}
//base class 
class Animal{
    //String color;

    void eat(){
        System.out.println("eats");
    }

    void breathe(){
        System.out.println("brethe");
    }
}

class Mamals extends Animal {
    int legs;
}


class Fish extends Animal{
    void swim(){
        System.out.pritnln("swim");
    }
}

class Birds extends Animal{
    void fly(){
        System.out.println("fly");
    }
}

//class Dog extends Mamals{
   // String breds;
//}

//Derived class
//class Fish extends Animal{
    // int fins;

   //  void swim(){
       // System.out.println  ("swims in water");
    // } 
//}


