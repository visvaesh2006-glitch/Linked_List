package polymorphism;

public class compile {


    // methods with same name but different arguments , diff argument order , diff return type
    // this type of polymorphism is known as static or compile time polymorphism
    // this occur by function overloading
    int add(int a,int b){
        return a+b ;
    }

    double add(double a,int b){
         return a+b;
    }

    double add(int a,double b){
        return a+b;
    }


    static void main(String[] args) {

         compile obj1 = new compile();
         // which method to call would be decided during compile time
         System.out.println(obj1.add(1,2.1));
         System.out.println(obj1.add(2.2,1));

    }
}
