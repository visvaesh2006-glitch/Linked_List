import java.util.Arrays;

public class pathmatrix {

    static void main(String[] args) {

        Boolean[][] maze = {{true,true,true},
                {true,true,true},
                {true,true,true}};
        int[][] path = new int[maze.length][maze[0].length];
        printmat(0,0,"",maze,path,1);
    }

    static void printmat(int row, int col, String p, Boolean[][] maze,int[][] path,int step) {

        if (row == maze.length - 1 && col == maze[0].length - 1) {
            path[row][col] = step;
            System.out.println(p);
            for(int[] arr:path){
                System.out.println(Arrays.toString(arr));
            }
            path[row][col] = 0;
            return;
        }

        if (maze[row][col] == false) {
            return;
        }

        maze[row][col] = false;
        path[row][col] = step;

        // (down)
        if (row < maze.length - 1) {
            printmat(row + 1, col, p + "D", maze,path,step+1);
        }
        // (right)
        if (col < maze[0].length - 1) {
            printmat(row,col + 1, p + "R", maze,path,step+1);
        }
        // (up)
        if (row > 0) {
            printmat(row-1,col,p+"U",maze,path,step+1);
        }
        // (left)
        if (col > 0) {
            printmat(row,col-1,p+"L",maze,path,step+1);
        }

        maze[row][col] = true;
        path[row][col] = 0;
    }

}
