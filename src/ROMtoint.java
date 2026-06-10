public class ROMtoint {

    public static void main(String[] args){
        System.out.println(romanToInt("MMMCMXCIX"));
    }

    public static int romanToInt(String s) {

        int ans = 0;
        for (int i = 0; i < s.length() ; i++) {

            if(i!=s.length()-1 && s.charAt(i) == 'I' && s.charAt(i+1) == 'V' ){
                i+=1;
                ans+=4;
                continue;
            }
            if(i!=s.length()-1 && s.charAt(i) == 'I' && s.charAt(i+1) == 'X' ){
                i+=1;
                ans+=9;
                continue;
            }
            if(i!=s.length()-1 && s.charAt(i) == 'X' && s.charAt(i+1) == 'L' ){
                i+=1;
                ans+=40;
                continue;
            }
            if(i!=s.length()-1 && s.charAt(i) == 'X' && s.charAt(i+1) == 'C' ){
                i+=1;
                ans+=90;
                continue;
            }
            if(i!=s.length()-1 && s.charAt(i) == 'C' && s.charAt(i+1) == 'D' ){
                i+=1;
                ans+=400;
                continue;
            }
            if(i!=s.length()-1 && s.charAt(i) == 'C' && s.charAt(i+1) == 'M' ){
                i+=1;
                ans+=900;
                continue;
            }

            if(s.charAt(i)=='I'){
                ans+=1;
                continue;
            }
            if(s.charAt(i)=='V'){
                ans+=5;
                continue;
            }
            if(s.charAt(i)=='X'){
                ans+=10;
                continue;
            }
            if(s.charAt(i)=='L'){
                ans+=50;
                continue;
            }
            if(s.charAt(i)=='C'){
                ans+=100;
                continue;
            }
            if(s.charAt(i)=='D'){
                ans+=500;
                continue;
            }
            if(s.charAt(i)=='M'){
                ans+=1000;
                continue;
            }

        }
        return ans;
    }
}
