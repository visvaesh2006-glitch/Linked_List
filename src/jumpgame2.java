import java.util.Arrays;

public class jumpgame2 {

    static void main(String[] args) {

        int[] nums= {1,1,1,1,1,1,1};
        System.out.println(jump(nums));
    }

    public static int jump(int[] nums) {

        int max = 0;
        int ans = 0;
        int jump = 0;

        for(int i = 0; i < nums.length ; i++) {

            if (max >= nums.length - 1)
            {
                return ans;
            }

            jump = i + nums[i];

            if(jump > max) {
                max = Math.max(max, jump);
                ans += 1;
            }
        }
        return ans;
    }
}
