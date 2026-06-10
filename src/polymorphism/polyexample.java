package polymorphism;

public class polyexample {

    int num;

    public polyexample(int num) {
        this.num = num;
    }

    @Override
    public String toString() {
        return "polyexample{" +
                "num=" + num +
                '}';
    }



    static void main(String[] args) {
      //  Object obj = new Object();
       // obj.toString();

        polyexample obj = new polyexample(7);
        // in this case , i have to make the obj to show the num value when printrd
        System.out.println(obj);
    }




}
