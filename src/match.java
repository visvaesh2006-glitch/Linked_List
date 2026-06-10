import java.util.ArrayList;
import java.util.List;

public class match {

    static void main(String[] args) {
        String[][] arr = {{"phone","blue","pixel"},{"computer","silver","lenovo"},{"phone","gold","iphone"}};
        List<List<String>> items =  new ArrayList<>();




        //ArrayList<ArrayList<String>> items = new ArrayList<>();
        System.out.println(countMatches(items,"type","phone"));
    }

    public static int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {

       int index;
       int count = 0;

       if(ruleKey.equals("type")){
           index = 0;
       }

       else if(ruleKey.equals("color")){
           index = 1;
       }

       else{
           index = 2;
       }

       for(int i = 0; i < items.size(); i++) {
            List<String> check = items.get(i);

            if(check.get(index).equals(ruleValue)){
                count+=1;
            }

        }
       return count;
    }
}
