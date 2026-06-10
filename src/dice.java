import java.util.ArrayList;
import java.util.List;

public class dice {

    static void main() {
        int tar = 6;
        //dicesub("",tar);
        System.out.println(dicesublist("",tar));
    }


    static List<String> dicesublist(String pro, int tar) {
        List<String> list = new ArrayList<>();

        if(tar == 0){
            list.add(pro);
            return list;
        }

        for (int i = 1; i <= tar ; i++) {
            List<String> local = dicesublist(pro+i,tar - i);
            list.addAll(local);
        }
        return list;
    }



 /*
    static void dicesub(String pro, int tar) {

        if(tar == 0){
            System.out.println(pro);
        }

        for (int i = 1; i <= tar ; i++) {
             dicesub(pro+i,tar - i);
        }

    }

  */
}
