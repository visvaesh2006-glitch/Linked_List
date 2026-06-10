package OOPS.OOP5;

public class DAUGHTER extends parentclass{


    public DAUGHTER(int num,String str) {
        super(num,str);
    }

    @Override
    void identity() {
        System.out.println("I am erica");
    }

    @Override
    void interest() {
        System.out.println("I like to roast my brother");
    }
}
