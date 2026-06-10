package polymorphism;

public class runtime {

    static void main(String[] args) {
        Black black = new Black();
        Red red = new Red();
        //black.property();
        //red.property();
        // parent or super class reference to child class object
        colour clr = new Black();
        colour clr2 = new colour();
        //when a parent or super class referenece access an overrided method then which
        // method to be selected depends on the type of the object
        clr.property();
        //clr2.property();


        // example of overrriding

    }
}
