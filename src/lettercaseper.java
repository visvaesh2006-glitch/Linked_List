import java.util.ArrayList;
import java.util.List;

public class lettercaseper {

    static void main() {

       String un = "3z4";
        System.out.println(letterCasePermutation(un));
    }

    public static List<String> letterCasePermutation(String un) {
        return permutation("",un);
    }

    static List<String> permutation(String pro, String un) {

        List<String> arr = new ArrayList<>();
        if (un.isEmpty()) {
            arr.add(pro);
            return arr;
        }

        char ch = un.charAt(0);


         List<String> left;
         List<String> right;
        if (ch >= 60) {

            left = permutation(pro + Character.toLowerCase(ch), un.substring(1));
            right = permutation(pro + Character.toUpperCase(ch), un.substring(1));
        } else {
            return permutation(pro + ch, un.substring(1));
        }

        arr.addAll(left);
        arr.addAll(right);
        return arr;
    }

}
