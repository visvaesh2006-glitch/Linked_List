public class duplicate3 {

    static void main(String[] args) {

        int[] nums = {1,1,1,2,2,2,3,3,3};
        System.out.println(removeDuplicates(nums));
    }

    public static int removeDuplicates(int[] nums) {

        int i = 0;
        int j = 0;
        int ct = 0;
        int copy = 0;

        while (j < nums.length){

            copy = nums[i];

            if(i>0 && nums[i] == nums[i-1]){
                 ct+=1;
            }
            else{
                ct = 0;
            }


            if(ct>1 && nums[j]>copy){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i+=1;
                j+=1;
                continue;
            }
            else{
                if(ct>1 && nums[j]<=copy){
                    j+=1;
                    continue;
                }
            }


            if(i>0 && nums[i]<nums[i-1] && nums[j]>nums[i])
            {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i+=1;
                j+=1;
                continue;
            }
            else{
                if(i>0 && nums[i]<nums[i-1] && nums[j]<=nums[i]){
                    j+=1;
                    continue;
                }
            }

            i+=1;
            j+=1;

        }
        return i;
    }
}
