public class Maze {

    static void main() {
        int row = 3;
        int col = 3;
        System.out.println(totpath(row,col));
    }


    static int totpath(int row, int col) {

        if(row == 1 || col == 1){
           return 1;
        }

        //left call (down)
        int left = totpath(row-1,col);
        //right call (right)
        int right = totpath(row,col-1);
        return left + right;

    }
}
