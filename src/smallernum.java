import java.util.Arrays;

public class smallernum {
    static void main(String[] args) {
       int[] nums = {7,7,7,7};
        System.out.println(Arrays.toString(smallerNumbersThanCurrent(nums)));

    }

    public static int[] smallerNumbersThanCurrent(int[] nums) {

        int[] ans = new int[nums.length];

        for (int i = 0; i < nums.length ; i++) {
            for (int j = 0; j < nums.length ; j++) {
                if(nums[j] < nums[i]){
                    ans[i]+=1;
                }
            }
        }
        return ans;
    }
}
