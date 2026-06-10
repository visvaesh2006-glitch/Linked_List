import java.util.ArrayList;
import java.util.List;

public class Truncate {

    static void main() {
        System.out.println(truncateSentence("Hello how are you Contestant",4));
    }

    public static String truncateSentence(String s, int k) {

        String str="";
        String[] arr = s.split(" ");
        int p = 0;

        for (int i = 0; i < arr.length ; i++) {
            str = str + arr[i];


            if(p == k-1){
                return str;
            }

                str = str + " ";
                p+=1;
        }
      return str;
    }


}
