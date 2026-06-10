public class nonrepeat {

    static void main(String[] args) {
        String s = "aabb";
        System.out.println(nonrepeat.firstUniqChar(s));

    }

   public static int firstUniqChar(String s) {

        if(s.length() == 1){
            return 0;
        }


        int arr[] = new int[26];
        int i = 0;
        int j  = 0;
        int ascii = 0;

       for (i = 0; i < s.length()-1 ; i++) {
           ascii = s.charAt(i) - 'a';
           if (arr[ascii] == 0) {
               for (j = i + 1; j < s.length(); j++) {
                   if (s.charAt(i) == s.charAt(j)) {
                       arr[ascii] += 1;
                       break;
                   }
               }
               if (arr[ascii] == 0) {
                   return i;
               }
           }
       }
       if(i == s.length()-1 && arr[s.charAt(i) - 'a'] == 0){
           return i;
       }
       return -1;
     }
}