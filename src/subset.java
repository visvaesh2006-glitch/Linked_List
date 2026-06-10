import java.util.ArrayList;
import java.util.List;

public class subset {

    static void main() {
        int[] nums = {1,2,3};
        System.out.println(subsets(nums));
    }

    public static List<List<Integer>> subsets(int[] nums){
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());

        for (int i = 0; i < nums.length ; i++) {
            int insize = outer.size();
            for (int j = 0; j < insize ; j++) {
                List<Integer> inner = new ArrayList<>(outer.get(j));
                inner.add(nums[i]);
                outer.add(inner);
            }
        }

        return outer;

    }


}
