public class exhaust {


    static void main(String[] args) {

    }

    public static  int balancedStringSplit(String s) {

        int r = 0;
        int l = 0;
        int ans = 0;

        for (int i = 0; i < s.length() ; i++) {

            if(s.charAt(i) == 'L'){
                l+=1;
            }
            if(s.charAt(i) == 'R'){
                r+=1;
            }

            if(l==r && l>0 && r>0){
                ans+=1;
                r=0;
                l=0;
            }
        }
        return ans;
    }



}
