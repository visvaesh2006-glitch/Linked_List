package OOPS.OOP5;

//abstract class
// keeps my code clean ,,, if a method is needed to be  overrided then declare it as abstract method
abstract public class parentclass {

    // we can create instance variable inside abstract class
    int num;
    String str;

    // can we create constructors inside abstract classes


    public parentclass(int num, String str) {
        this.num = num;
        this.str = str;
    }

    abstract void identity();
    abstract void interest();
}
