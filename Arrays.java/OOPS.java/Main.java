//package Arrays.java.OOPS.java;

public class Main {
    public static void main(String[] args) {
        Person p1 = new Person();
        p1.age = 24;
        p1.name = "Tushar";

        Person p2 = new Person(31, " kuch bhi");
       // p2.age = 52;
       // p2.name="Nora fatehi";

       // System.out.println(p1.age+ " "+ p1.name);
       // System.out.println(p2.age+" "+p2.name);

      //  p1.eat();
        p2.walk();
        p2.walk(2);

        System.out.println(Person.count);// There are two person are made //
    }
    
}
class Person {
    String name;
    int age;
      
         static int count;
    public Person (){//Default constructors//

        count++;
        System.out.println("creating an object");
    }

         public Person(int age, String name){
                this();//This Keyword//
              name = name;
              age = age;
         }

    void walk(){
        System.out.println(name + "is walking.");
    }
    void eat() {
        System.out.println(name + "is eating.");
        
    }
    void walk (int steps){
        System.out.println(name + " walked " + steps + "steps");

    }
}
