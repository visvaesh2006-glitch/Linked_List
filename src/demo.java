import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class demo{
    static void main() {
        int[] arr = {1,2,2};
        System.out.println(subdub(arr));
    }

    /*
    static List<List<Integer>> sub(int[] arr) {

     List<List<Integer>> outer = new ArrayList<>();
     outer.add(new ArrayList<>());

        for (int i = 0; i < arr.length ; i++) {
            int insize = outer.size();
            for (int j = 0; j < insize ; j++) {
                  List<Integer> inner = new ArrayList<>(outer.get(j));
                  inner.add(arr[i]);
                  outer.add(inner);
            }
        }
      return outer;

    }
}

     */
    static List<List<Integer>> subdub(int[] nums) {

        Arrays.sort(nums);

        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());
        int start = 0;
        int end = 0;

        for (int i = 0; i < nums.length ; i++) {
            start = 0;

            if(i>0 && nums[i] == nums[i-1]){
                start = end + 1;
            }
            end = outer.size() - 1;

            for (int j = start; j <= end ; j++) {
                List<Integer> inner = new ArrayList<>(outer.get(j));
                inner.add(nums[i]);
                outer.add(inner);
            }
        }
        return outer;

    }
}