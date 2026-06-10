package OOPS.OOP3;

import OPS.obj;

public class Boxtype extends Box {

    String type = "cardboard";

    Boxtype(){
//        super();
  //      this.type = "Glass";
    }


 /*   @Override
    void justprint(){
        System.out.println(this.str);
        this.str = "Learning";
    }

    @Override
    int value(){
        int a = 2;
        return a + 6;
    }

  */

    Boxtype(int height){
        super(height);
    }

    static void main(String[] args) {
        Boxtype obj = new Boxtype();
        //obj.justprint();
        obj.length = 2;

    }





    /*
    Boxtype(Boxtype obj) {
        super(obj);
        this.type = "diamond";
    }

     */

  /*  public Boxtype(double height, double length, double width, int weight, String type) {
        super(height, length, width, weight);
        super.height = 0;
        System.out.println(this.height);
        this.type = type;
    }

   */


}
