public class gram {
    static void main(String[] args) {

        String s = "anagram";
        String t = "nagarat";
        System.out.println(isAnagram(s, t));
    }


    public static boolean isAnagram(String s, String t) {

        int[] arr = new int[26];
        for (char ch : s.toCharArray()) {
            int num = (int) ch - 97;
            arr[num] += 1;
        }

        for (char ch : t.toCharArray()) {
            int num = (int) ch - 97;
            arr[num] -= 1;
        }

        for (int a : arr) {
            if (a == 1) {
                return false;
            }
        }
        return true;

    }
}


