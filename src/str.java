public class str {

    static void main(String[] args) {

        String[] sentences = {"alice",""};
        System.out.println(mostWordsFound(sentences));
    }

    public static int mostWordsFound(String[] sentences) {
    int max = 0;


    if(sentences.length==1){
        return 1;
    }
    for (int i = 0; i < sentences.length ; i++) {
            int count = 1;
            String str = sentences[i];
            for (int j = 0; j<str.length(); j++) {
                if(str.charAt(j) == ' '){
                    count+=1;
                }
            }
            max = Math.max(count,max);
       }
       return max;
    }

}
