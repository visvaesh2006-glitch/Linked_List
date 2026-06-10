import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class chrono {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String n = sc.nextLine();
        String vow = "";

        for (int i = 0; i < n.length() ; i++) {
            char ch = n.charAt(i);
            if(ch == 'a'||ch == 'e'||ch == 'i'||ch == 'o'||ch == 'u'){
                vow = vow + ch;
            }
        }

        char[] arr = vow.toCharArray();
        Arrays.sort(arr);
        String ans = new String(arr);
        System.out.println(ans);

        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    }
}
