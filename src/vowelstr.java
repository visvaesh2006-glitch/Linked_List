import java.util.*;

public class vowelstr {

    static void main(String[] args) {
        System.out.println(reverseVowels("aeiou"));
    }

    public static String reverseVowels(String s) {

        String up = "";
        int c = 0;
        ArrayList<String> arr = new ArrayList<String>();

        for (int i = s.length()-1 ; i >=0  ; i--) {

            if(s.charAt(i) == 'A'||s.charAt(i) == 'E'||s.charAt(i) == 'I'||s.charAt(i) == 'O'||s.charAt(i) == 'U'||
                    s.charAt(i) == 'a'||s.charAt(i) == 'e'||s.charAt(i) == 'i'||s.charAt(i) == 'o'||s.charAt(i) == 'u')
            {
                // the char is converted into string
                arr.add(String.valueOf(s.charAt(i)));
            }
        }

        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == 'A'||s.charAt(i) == 'E'||s.charAt(i) == 'I'||s.charAt(i) == 'O'||s.charAt(i) == 'U'||
                    s.charAt(i) == 'a'||s.charAt(i) == 'e'||s.charAt(i) == 'i'||s.charAt(i) == 'o'||s.charAt(i) == 'u')
            {
                up = up + arr.get(c);
                c+=1;
            }
            else{
                up = up + s.charAt(i);
            }
        }
        return up;
    }
}