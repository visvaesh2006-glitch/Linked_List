public class multiple {

    static void main(String[] args) {
       smallestEvenMultiple(10);
    }

    public static int smallestEvenMultiple(int n) {

        if(n%2 == 0){
            return n;
        }

        else{
            return n*2;
        }
    }
}
