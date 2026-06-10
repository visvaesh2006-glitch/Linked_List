package OOPS.OOP3;
// parent class
public class Box {


    // this class is used to set or initialize the dimensions of a box ( like length , width, height)
    double length;
    double width = 2.4;
    double height;
    String str = "Learning inheritance";
    //double weight;

    Box() {

        // Default constructor
        super();
        this.length = 11.1;
        this.width = 11.2;
       // this.height = 11.3;
      //  super();  // invokes the object class
    }



    //To find the dimensions of a cube = a^3
   /* public Box(double side) {
        this.height = side;
        this.width = side;
        this.length = side;
    }
    */

    public Box(int height){
        System.out.println(this.height);
    }




    //To find the dimension of a rectangle
    public Box(double length, double width) {
        this.length = length;
        this.width = width;
    }



    // To set the three parameters
    public Box(double height, double length, double width) {
        this.height = height;
        this.length = length;
        this.width = width;
    }

    //copy constructor
    Box(Box obj){
        this.length = obj.length;
        this.width = obj.width;
        this.height = obj.height;
    }

    //method
      void justprint(){
        //System.out.println(this.str);
        //this.str = "Learning";
    }

     int value(){
        int a = 5;
        return a;
    }



}
