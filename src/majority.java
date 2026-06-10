import java.util.Arrays;

public class majority {

    static void main(String[] args) {

        int[] nums = {5,5};
        System.out.println(majorityElement(nums));
    }

    public static int majorityElement(int[] nums) {

        int count = 1;
        int index = 0;
        Arrays.sort(nums);
        int len = nums.length / 2;

        for (int i = 0; i < nums.length; i++) {
            if (i>0 && nums[i] == nums[i - 1] ) {
                count += 1;
            }
            else{
                count=1;
            }

            if(count>len) {
                index = i;
            }
        }
        return nums[index];
    }
}
