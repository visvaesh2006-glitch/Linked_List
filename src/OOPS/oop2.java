package OOPS;

// A Package is nothing but a folder ... which can consist of many folders (packages) and files(java files or text files)

// Purpose of a Package : If we need more than one class to have same name, In default ,we cannot do it ..it
// shows "file already exist" error ... Instead , if we save same files name in different packages , it considers it us different files

// The above name "package OOPS" , denotes the stack of the particular file ... this oop2 file is inside the package named OOPS

// import => ... this keyword helps java to know where a particular file exist , when we use the file like calling a function ..this import keyword imports every function and properties whose access specifier is "public" or defualt , but when it's access specifier is set as protected or private ,we cannot import it,
// followed by import statement , we could see the path of the file like import static OPS.something.hello;

public class oop2 {

    static void main(String[] args) {

        Human visvaesh = new Human(19,"SRI VISVAESH S K",false,100000);
        //Human dinesh = new Human(20,"DINESH S",false,200000);
        //Human santhosh = new Human(21,"SANTHOSH T",false,300000);

         Human.population+=1;
         //visvaesh.population+=1; static variables or methods need not to be accessed via objects
         System.out.println(Human.population);
         System.out.println(visvaesh.population);

         oop2 obj = new oop2();
         obj.greeting();

    }


    int a;
    // static method
    static void hey(){
       // oop2 obj = new oop2();
        //obj.greeting();
        //obj.a = 10;
    }

    // Non-static method
    void greeting(){
        //hey();
        greet();
        System.out.println("GOOD MORNING");
    }

    void greet(){
        System.out.println("good");
    }






}

class Human{
    // basic traits of an human
    int age;
    String name;
    boolean married;
    int salary;
    static long population;

    Human(int age,String name,boolean married,int salary){

        this.age = age;
        this.name = name;
        this.married = married;
        this.salary = salary;

        //Human.population += 1;
    }


}

// C:\Users\visvesh\IdeaProjects\FREE\src\OPS\OP\OS

