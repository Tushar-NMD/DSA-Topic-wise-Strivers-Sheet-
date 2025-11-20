//package .vscode.2DArrays.java.oops.java;

public class constructor {
    public static void main (String args[]){
//constructor overloading 
    Student s1 = new Student();
        s1.name = "tushar";
        s1.roll = 123;
        s1.password = "abc";
        s1.marks[0] = 100;
        s1.marks[1] = 65;
        s1.marks[2] = 96;

        //for some reson s1 pswrd bhul h+gay 
//shalow copy constructor 
        Student s2 = new Student(s1);
        s1.marks[2] = 99;
        s2.password = "vbk";
        
        for(int i=0; i<3; i++) 
        {
           System.out.println(s2.marks[i]);
        }

        
       // System.out.println(s1.name);
       

    }
    
}

class Student {
    String name;
    int roll;
    String password;
    int marks[];

//copy construcor
//shalow copy 
   // Student(Student s1){
    //    marks = new int[3];
     //   this.name = s1.name;
       //  this.roll = s1.roll;
      //   this.marks = s1.marks;

      Student (Student s1){
        marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        for(int i=0; i<marks.length; i++){
            this.marks[i] = s1.marks[i];

        }

      }

   // }
      Student(){
        marks = new int[3];
        System.out.println("constructor is called");

      }

//constructor has only method name not return type 
    Student(String name ){//non parameterzed
       // System.out.println("constuctor is called");
        //this.name use kiya hai kyu ki name ko pahle print krawna hai 
        marks = new int[3];
        this.name = name;
    }

    Student(int roll){
        marks = new int[3];
        this.roll = roll;

    }
}
