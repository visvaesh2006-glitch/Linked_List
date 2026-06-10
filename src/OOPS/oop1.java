package OOPS;

import java.util.Arrays;

public class oop1 {

    static void main() {
        //student visvaesh; /*(this is just declaration , still not instantiated) */

        // default constructor
        student visvaesh = new student();// creating object to a class is known as instantiation
        // passing arguments inside the constructor (Argument constructor)
        student dinesh = new student("DINESH",7,99.95f);

        //visvaesh.changename("CONFUSE");
        System.out.println(visvaesh.name);
        System.out.println(visvaesh.regno);
        System.out.println(visvaesh.marks);
        visvaesh.greetings();

        System.out.println(dinesh.name);
        System.out.println(dinesh.regno);
        System.out.println(dinesh.marks);

        //passing an object to a constructor ( the constructor takes thr value from the object)
        student random = new student(dinesh);
        System.out.println(random.name);
        System.out.println(random.marks);
        System.out.println(random.regno);


    }


}
class student{
    // class is a logical construct and it is a template to an object ,
    // also we can create our own datatype using classes
    // properties
    String name;
    int regno;
    float marks;


    // creating a constructor
    // default constructor
    /*student(){
        // constructor is a special function
        // usage of "this" keyword
        // the object which access the property of the class will be replaced by this "this"
        // for eg: this.name = "SRI VISVAESH" is replaced by visvaesh.name = "SRI VISVAESH"
        this.name = "SRI VISVAESH";
        this.marks = 92.5f;
        this.regno = 56;
    }

     */
    // calling a constructor from a constructor .
    student(){
        // calling a constructor from this constructor
        // here the "this" keyword is replaced by the name of the constructor "student"
        this("VISVAESH",56,92.5f);
    }

    //methods (functions)
    void greetings(){
        System.out.println("GOOD MORNING");
    }

    void changename(String name){
        name = name;
    }


    // Argument constructor
    student(String peir , int num , float mathipen){
        name = peir;
        // here the "this" keyword is replaced by the object accessing this constructor
        this.regno = num;
        this.marks = mathipen;
    }

    //passing an object to a constructor
    student(student dinesh){
        this.name = dinesh.name;
        this.regno = dinesh.regno;
        this.marks = dinesh.marks;
    }

}