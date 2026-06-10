package OOPS.OOP5;

public class run {
    static void main(String[] args) {
        // can we create objects to the abstract classes
        parentclass obj = new parentclass(0,"parent's_object") {
            @Override
            void identity() {

            }

            @Override
            void interest() {

            }
        };


        SON obj1 =new SON(56,"visvaesh");
        obj1.identity();
        obj1.interest();
        System.out.println(obj1.num);
        System.out.println(obj1.str);

        DAUGHTER obj2 = new DAUGHTER(65,"erica");
        obj2.identity();
        obj2.interest();
        System.out.println(obj2.num);
        System.out.println(obj2.str);
     }
}
