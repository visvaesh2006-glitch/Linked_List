import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class permutII {

    static void main() {
        int[] nums={2,4,2,4};
        System.out.println(permuteUnique(nums));
    }

    public static List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<Integer> un = new ArrayList<>();
        List<Integer> pro = new ArrayList<>();
        for (int i = 0; i < nums.length ; i++) {
            un.add(nums[i]);
        }
        return permutarr(pro,un);
    }



    static List<List<Integer>> permutarr(List<Integer> pro, List<Integer> un) {

        List<List<Integer>> local = new ArrayList<>();

        if (un.size() == 0) {
            local.add(new ArrayList<>(pro));
            return local;
        }

        int first = un.get(0);

        for (int i = 0; i <= pro.size(); i++) {


            if (i > 0 && pro.get(i - 1) == first) {
                break;
            }

            List<Integer> newPro = new ArrayList<>(pro);
            newPro.add(i, first);

            List<Integer> newUn = new ArrayList<>(un);
            newUn.remove(0);

            local.addAll(permutarr(newPro, newUn));
        }

        return local;
    }

}
