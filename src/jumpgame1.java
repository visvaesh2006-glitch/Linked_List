public class jumpgame1 {


    static void main(String[] args) {
        int[] nums = {100000,1,1,1,1};
        System.out.println(canJump(nums));
    }

    public static boolean canJump(int[] nums) {
        int maxmove = 0;
        for (int i = 0; i < nums.length; i++) {
            if(i>maxmove){
                return false;
            }
            maxmove = Math.max(maxmove,i+nums[i]);
        }
        return true;
    }
}
