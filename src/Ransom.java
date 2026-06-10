import OPS.obj;

public class Ransom {

    static void main(String[] args) {
        String ransomnote = "aaabbbbbb"; //aab
        String magazine = "ababbbbaa"; //aa
        Ransom obj = new Ransom();
        System.out.println(obj.canConstruct(ransomnote,magazine));
    }

    public boolean canConstruct(String ransomNote, String magazine) {

        StringBuilder sb = new StringBuilder(magazine);


        int len1 = ransomNote.length();
        int len2 = magazine.length();
        for (int i = 0; i < len1 ; i++) {//aa
            for (int j = 0; j < sb.length(); j++) {//aab

                if(ransomNote.charAt(0) == sb.charAt(j)){
                    ransomNote = ransomNote.substring(1);
                    sb.deleteCharAt(j);
                    break;
                }


            }
        }
        if(ransomNote.isEmpty()){
            return true;
        }
        return false;
    }
}
