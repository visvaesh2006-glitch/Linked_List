public class str1 {

    static void main(String[] args) {
        String word1 = "abc";
        String word2 = "pqr";
        System.out.println(mergeAlternately(word1,word2));
    }


    public static String mergeAlternately(String word1, String word2) {

        String ans = "";
        int max = Integer.max(word1.length(),word2.length());
        int w1 = 0;
        int w2 = 0;

        for (int i = 0; i < max ; i++) {

            if(w1<word1.length()){
                ans = ans + word1.charAt(w1);
                w1+=1;
            }

            if(w2<word2.length()){
                ans = ans + word2.charAt(w2);
                w2+=1;
            }
        }
        return ans;
    }



}




