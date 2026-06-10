public class removeele {

    static void main(String[] args) {
        int[] nums = {1,3,2,2,5,1,0,3};
        int val = 3;
        System.out.println(removeElement(nums,val));
    }

    public static int removeElement(int[] nums, int val) {

        int start = 0;
        int end = nums.length-1;
        int count = 0;

        while(start<=end){

            if(nums[start] == val && nums[end]!=val){
                int temp = nums[start];
                nums[start] = nums[end];
                nums[end] = temp;
                start+=1;
                count+=1;
                end-=1;

            }

            else if(nums[start] == val && nums[end]==val){
                end-=1;
            }

            else {
                if (nums[start] != val) {
                    start += 1;
                    count += 1;
                }
            }

        }
        return count;
    }
}
