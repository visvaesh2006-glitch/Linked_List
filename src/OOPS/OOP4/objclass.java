package OOPS.OOP4;

import OPS.obj;

public class objclass  {

    // these methods are override methods of object class .. we can override every methods mentioned below
    int num;
    String name;


    public objclass(int num) {
        this.num = num;
        this.name = "visvaesh";
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public boolean equals(Object obj) {
        // compares wheather the num in obj1 == the num in obj2 ... the obj is casted from object class type to objclass type to access the instance variables
        return this.num == ((objclass)obj).num;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public String toString() {

        return name;
    }

    static void main(String[] args) {
        //hashcode
        objclass obj1 = new objclass(7);
        objclass obj2 = obj1;
        objclass obj3 = new objclass(7);

        //  Instanceof operator
       // System.out.println();

        //Getclass
       // this obj1.getclass() stores in heap memory
       // System.out.println(obj1.getClass());
       // System.out.println(obj1.getClass().getClasses());
       // System.out.println(obj1.getClass().hashCode());
       // System.out.println(obj1.getClass().getConstructors());
       // System.out.println(obj1.getClass().getFields());
       // System.out.println(obj1.getClass().getPackage());




        // System.out.println(obj.hashCode());
        // System.out.println(obj2.hashCode());
        // System.out.println(obj3.hashCode());

       /*if(obj1 == obj2) // this refers wheather both the referenece obj and obj3 point to the same object
       {
           System.out.println("both refer to same objects");
       }

       if(obj1.equals(obj3)){
           System.out.println("both objects consist of same values");
       }

        */
    }

}
