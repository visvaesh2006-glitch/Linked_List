public class common {

    static void main(String[] args) {

        String[] strs = {"a"};
        System.out.println(longestCommonPrefix(strs));
    }

    public static String longestCommonPrefix(String[] strs) {

        String pre = "";
        String copy = "";

        if(strs.length == 1 && strs[0].length()==1) {
            return strs[0];
        }

        for (int i = 0; i < strs.length-1; i++) {

            String first = strs[i];
            String second = strs[i+1];
            int length = Math.min(first.length(),second.length());

            for (int j = 0; j < length ; j++) {
               if(first.charAt(j) == second.charAt(j)){
                   pre = pre + first.charAt(j);
               }
              else{
                   break;
               }
            }

             if(pre.length() < copy.length() || i==0){
                   copy = pre;
             }
             pre="";
        }

        return copy;
    }
}
