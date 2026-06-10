import java.util.Arrays;

public class XOR {

    static void main(String[] args) {
        int[] encode = {1,2,3};
        int first = 1;
        System.out.println(Arrays.toString(decode(encode,first)));
    }


    public static int[] decode(int[] encoded, int first) {

        int anscount = 1;
        int[] ans = new int[encoded.length+1];
        ans[0] = first;

        for (int i = 0; i < encoded.length; i++) {
            ans[anscount] = encoded[i] ^ ans[anscount-1];
            anscount+=1;
        }
        return ans;
    }
}
