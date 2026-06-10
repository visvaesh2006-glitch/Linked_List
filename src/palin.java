import java.io.*;
import java.util.*;

public class palin {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String str = "";
        dectobin(n,str);

        System.out.println(str);
    }

    static void dectobin(int n,String str) {

       if(n == 0){
           return;
       }

       int rem = n % 2;
       n = n / 2;
       dectobin(n,str);
       str = str + rem;

    }

}
