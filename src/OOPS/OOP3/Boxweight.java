package OOPS.OOP3;

// child class
public class Boxweight extends Box {

    int weight;

    Boxweight(){
        super();
    }


  /*  Boxweight(int weight) {
        this.weight = weight;
    }

   */

    Boxweight(int height){
      //   super();
    }

    /*public main(double height, double length, double width, int weight) {
        this.weight = weight;
        super(height, length, width);
    }

     */

    Boxweight(double height, double length, double width, int weight) {
        super(height,length,width);
        this.weight = weight ;
    }




    // This operation of copy constructor is similat to this statement
    // Box box = new Boxweight(10,20,30,40);
    public Boxweight(Boxweight obj) {
        super(obj);
       // System.out.println(super.height);
        this.weight = weight;
        
    }

}

