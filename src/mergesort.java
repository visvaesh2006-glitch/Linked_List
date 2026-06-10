import java.util.ArrayList;
import java.util.List;

class mergesort{


    static void main(String[] args) {
        int[] nums = {4,3,2,7,8,2,3,1};
        System.out.println(findDisappearedNumbers(nums));
    }

    public static List<Integer> findDisappearedNumbers(int[] nums) {

        List<Integer> arr = new ArrayList<>();

        for(int i=0; i<nums.length ; i++){

            int cp = Math.abs(nums[i]) - 1;

            if(nums[cp]<0){
                continue;
            }

            nums[cp] = nums[cp]*-1;

        }

        for(int i=0;i<nums.length ;i++){
            if(nums[i]>0){
                arr.add(i+1);
            }
        }

        return arr;

    }
}