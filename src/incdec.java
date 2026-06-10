import java.util.Objects;

public class incdec {

      static void main() {
        String[] operations = {"--X","X++","X++"};
        System.out.println(finalValueAfterOperations(operations));
    }

    public static int finalValueAfterOperations(String[] operations) {

        int x = 0;

        for (int i = 0; i < operations.length; i++) {

            if(operations[i].equals("X++") || operations[i].equals("++X")){
                x+=1;
            }

            else{
                x-=1;
            }
        }
       return x;
      }
}
