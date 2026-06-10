import java.util.ArrayList;
import java.util.List;

public class mazepath {

    static void main() {
        int row = 3;
        int col = 3;
        // printpath(row,col,"");
        //List<String> ans = new ArrayList<>();
        //printpathlist1(row,col,"",ans);
        //System.out.println(ans);
        //System.out.println(printpathlist2(row,col,""));
        System.out.println(printpathdiag(row,col,""));

    }
    static List<String> printpathdiag(int row, int col, String p) {

        List<String> ans = new ArrayList<>();

        if (row == 1 && col == 1) {
            ans.add(p);
            return ans;
        }

        //left call (down)
        if (row > 1) {
            ans.addAll(printpathdiag(row - 1, col, p + "D"));
        }
        //right call (right)
        if (col > 1) {
            ans.addAll(printpathdiag(row, col - 1, p + "R"));
        }
        if(row>1 && col>1) {
            ans.addAll(printpathdiag(row - 1, col - 1, p + "DI"));
        }

        return ans;
    }

}
/*
    static List<String> printpathlist2(int row, int col, String p) {

        List<String> ans = new ArrayList<>();

        if (row == 1 && col == 1) {
            ans.add(p);
            return ans;
        }

        //left call (down)
        if (row > 1) {
            ans.addAll(printpathlist2(row - 1, col, p + "D"));
        }
        //right call (right)
        if (col > 1) {
            ans.addAll(printpathlist2(row, col - 1, p + "R"));
        }

        return ans;
    }

}

 */


/*    static void printpathlist1(int row, int col, String p, List<String> ans) {

        if (row == 1 && col == 1) {
            ans.add(p);
            return ;
        }

        //left call (down)
        if (row > 1) {
            printpathlist1(row - 1, col, p + "D", ans);
        }
        //right call (right)
        if (col > 1) {
            printpathlist1(row, col - 1, p + "R", ans);
        }
    }
}

 */

/*
    static void printpath(int row, int col,String p) {

        if(row == 1 && col == 1){
            System.out.println(p);
            return;
        }

        //left call (down)
        if(row>1) {
            printpath(row - 1, col,p+"D");
        }
        //right call (right)
        if(col>1) {
            printpath(row, col - 1,p+"R");
        }

    }

 */




