package OOPS;

public class staticblock {

    // static variables
    static int a;
    static int b;

    //static block
    static{

        System.out.println("static block ran");
        a = 5;
        b = a * 5;
    }

    static void main(String[] args) {

    }

}
