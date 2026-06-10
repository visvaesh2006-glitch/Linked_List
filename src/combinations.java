import java.util.ArrayList;
import java.util.List;

public class combinations {

    static void main() {
        int n = 4;
        int k = 2;
        System.out.println(combine(n,k));
    }

    public static List<List<Integer>> combine(int n, int k) {
        List<Integer> create = new ArrayList<>();
        int c = 0;
        for (int i = 1; i <= n; i++) {
            create.add(i);
        }
        List<List<Integer>> ans = subsets(create, k);
        return ans;
    }


    public static List<List<Integer>> subsets(List<Integer> nums,int k){
        List<List<Integer>> ans = new ArrayList<>();
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());

        for (int i = 0; i < nums.size() ; i++) {
            int insize = outer.size();
            for (int j = 0; j < insize ; j++) {
                List<Integer> inner = new ArrayList<>(outer.get(j));
                inner.add(nums.get(i));
                outer.add(inner);

                if(inner.size() == k){
                    ans.add(inner);
                }


            }
        }

        return ans;

    }

}
