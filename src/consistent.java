import java.util.ArrayList;
import java.util.List;

public class consistent {

    static void main(String[] args) {

        String[] words = {"a"};
        System.out.println(uniqueMorseRepresentations(words));
    }

    public static int uniqueMorseRepresentations(String[] words) {

        int c = 0;
        List<String> list = new ArrayList<>();
        String[] arr = {".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..", ".---", "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.", "...", "-", "..-", "...-", ".--", "-..-", "-.--", "--.."};



        for (int i = 0; i < words.length; i++) {
            String str = words[i];
            String emp = "";
            boolean ans = false;
            for (int j = 0; j < str.length(); j++) {
                char ch = str.charAt(j);
                int ascii = ch - 'a';
                emp = emp + arr[ascii];
            }

                if (i == 0) {
                    list.add(emp);
                    continue;
                }

                for (String s : list) {
                    if (emp.equals(s)) {
                        ans = true;
                    }
                }

                if (!ans) {
                    list.add(emp);
                }
            }

        return list.size();
    }

    }


