import java.util.ArrayList;
import java.util.List;

class combine {

    static void main() {
          int[] candidates = {2,3,6,7};
          int target = 7;
          System.out.println(combinationSum(candidates,target));
    }

    public static List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<Integer> pro = new ArrayList<>();
        return helper(pro,candidates,target,0);
    }

    static List<List<Integer>> helper(List<Integer> pro, int[] un, int target,int c) {

        List<List<Integer>> list = new ArrayList<>();

        if(target == 0){
            list.add(pro);
            return list;
        }


        for (int i = c; i < un.length; i++) {

            if(target<0){
                break;
            }


            List<Integer> newpro = new ArrayList<>(pro);

            newpro.add(un[c]);
            list.addAll(helper(newpro,un,target-un[i],c));
            c+=1;
        }

       return list;
    }
}
