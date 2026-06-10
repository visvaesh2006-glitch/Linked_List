import java.util.ArrayList;
import java.util.List;

public class permutations {

    static void main() {
        //permut("", "abc");
        //System.out.println(permutlist("","abc"));
        System.out.println(permutcount("","abcde"));
    }

    static int permutcount(String pro, String un) {

        // specific for this call
        int count = 0;

        // base condition
        if (un.isEmpty()) {
            count+=1;
            return count;
        }

        //body
        char ch = un.charAt(0);
        for (int i = 0; i <= pro.length() ; i++) {
            String first = pro.substring(0,i);
            String second = pro.substring(i,pro.length());
            // the ans from 'list' is stored in 'all
            count = count  + permutcount(first + ch + second,un.substring(1));
            // now add the local ans to the common list for this call
        }
         return count;
    }


}

  /*   static List<String> permutlist(String pro, String un) {

         // specific for this call
         List<String> list = new ArrayList<>();

         // base condition
         if (un.isEmpty()) {
             list.add(pro);
             return list;
         }

         //body
         char ch = un.charAt(0);
         for (int i = 0; i <= pro.length() ; i++) {
             String first = pro.substring(0,i);
             String second = pro.substring(i,pro.length());
             // the ans from 'list' is stored in 'all'
             List<String> all = permutlist(first + ch + second,un.substring(1));
             // now add the local ans to the common list for this call
             list.addAll(all);
         }
         return list;

    }

   */

 /*
    static void permut(String pro, String un) {
        // base condition
        if (un.isEmpty()) {
            System.out.println(pro);
            return;
        }

        //body
        char ch = un.charAt(0);
        for (int i = 0; i <= pro.length() ; i++) {
            String first = pro.substring(0,i);
            String second = pro.substring(i,pro.length());
            permut(first + ch + second,un.substring(1));
        }
    }

  */


