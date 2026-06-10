public class isub {

    static void main() {
        String s = "axc";
        String t = "ahbgdc";
        System.out.println(isSubsequence(s,t));
    }



    public static boolean isSubsequence(String s, String t) {
        return sub(s,t,true,0,-1);
    }

    static boolean sub(String s, String t, boolean ans, int i, int max) {
        if(s.isEmpty()){
            return ans;
        }
        if(!s.isEmpty() && t.isEmpty()){
            ans = false;
            return ans;
        }

        if(s.charAt(0) == t.charAt(0)){
            if(i>max){
                max = i;
                ans = ans && true;
            }
            return sub(s.substring(1),t.substring(1),ans,i+1,max);
        }
        else{
            return sub(s,t.substring(1),ans,i+1,max);
        }
    }
}
