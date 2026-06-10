public class caps {

    static void main(String[] args) {
        String word = "leet";
        caps obj = new caps();
        System.out.println(obj.detectCapitalUse(word));
    }

    public boolean detectCapitalUse(String word) {

       int onlycaps = 0;
       int onlysmall = 0;
       int firstcap = -1;


        for (int i = 0; i < word.length(); i++) {

            if(word.charAt(i)>=65 && word.charAt(i)<=90){
                onlycaps+=1;
                firstcap=i;
            }

            else{
                if(word.charAt(i)>=97 && word.charAt(i)<=122){
                    onlysmall+=1;
                }
            }
        }

        if(onlycaps == word.length() || onlysmall == word.length() || firstcap==0){
            return true;
        }
      return false;
    }


}
