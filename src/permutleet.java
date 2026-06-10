import java.util.ArrayList;
import java.util.List;

public class permutleet {

    static void main(String[] args) {

       int[] nums = {2,3,3};
        System.out.println(permute(nums));
    }

    public static List<List<Integer>> permute(int[] nums) {
       List<Integer> un = new ArrayList<>();
        List<Integer> pro = new ArrayList<>();
        for (int i = 0; i < nums.length ; i++) {
            un.add(nums[i]);
        }
        return permutarr(pro,un);
    }

    static List<List<Integer>> permutarr(List<Integer> pro, List<Integer> un) {

        List<List<Integer>> local = new ArrayList<>();
        if(un.size() == 0){
             local.add(pro);
             return local;
         }

        int first = un.get(0);
         for (int i = 0; i <pro.size()+1; i++) {


                 List<Integer> newpro = new ArrayList<>(pro);
                 newpro.add(i, first);
                 List<Integer> newun = new ArrayList<>(un);
                 newun.remove(0);
                 local.addAll(permutarr(newpro, newun));
             }

        return local;
    }


}
