import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class combine2{

    static void main() {
        int[] candidates = {1,2,2,2,5};
        int target = 5;
        System.out.println(combinationSum2(candidates,target));
    }

    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {

        Arrays.sort(candidates);
        List<Integer> pro = new ArrayList<>();
        List<Integer> un = new ArrayList<>();
        for (int i = 0; i < candidates.length; i++) {
            un.add(candidates[i]);
        }
        return helper(pro,un,target,true);
    }

    static List<List<Integer>> helper(List<Integer> pro,List<Integer> un,int target,boolean ans) {

        List<List<Integer>> list = new ArrayList<>();
        if(target==0){
           list.add(pro);
           return list;
       }

        for (int i = 0; i < un.size() ; i++) {

            List<Integer> newpro = new ArrayList<>(pro);
            List<Integer> newun = new ArrayList<>(un);
            newpro.add(un.get(i));
            int newtar = target - un.get(i);
            for (int j = 0; j <= i; j++) {
                newun.remove(0);
            }

            if(newtar<0){
                break;
            }

            List<List<Integer>> local = (helper(newpro,newun,newtar,ans));

            if((list.size()==0 || local.get(0) != list.get(list.size()-1))){
                  list.addAll(local);
            }

        }

     return list;
    }


}