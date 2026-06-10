package OOPS.OOP3;

import OOPS.OOP4.accessmod;
import OPS.obj;

public class run extends accessmod{



    static void main(String[] args) {


      //   Boxtype box2 = new Boxtype(box);
       // Boxtype box3 = new Boxtype(12,13,14,15,"Mjolnir");
      //  Boxtype box = new Boxtype(10);
      //  System.out.println(box3.height +" "+ box3.length +" "+box3.width+" "+box3.weight+" "+box3.type);
       //  Boxtype obj1 = new Boxtype();
       //  obj1.justprint();
       //  Boxweight obj2 = new Boxweight();
       //  obj2.justprint();

       //  obj2.justprint();
       //  int a = 3 + obj2.value();



        // the error says name accessmod.name = public ,accessmode.rollno = public ,accessmode.pass = public
        // what if I could do this ,,, this would become public case , but here in protected case
        // the memebers could only be accessed via subclass not the parent class
        //accessmod obj = new accessmod();
        run obj = new run();
        System.out.println(obj.name);
        System.out.println(obj.rollnum);
        System.out.println(obj.pass);

    }

}
