public class whybacktrack {

    static void main(String[] args) {
        Boolean[][] maze = {{true,true,true},
                            {true,true,true},
                            {true,true,true}};
        pathrestriction3(0, 0, "", maze);
    }

    static void pathrestriction3(int row, int col, String p, Boolean[][] maze) {

        if (row == maze.length - 1 && col == maze[0].length - 1) {
            System.out.println(p);
            return;
        }

        if (maze[row][col] == false) {
            return;
        }

        maze[row][col] = false;
        // (down)
        if (row < maze.length - 1) {
            pathrestriction3(row + 1, col, p + "D", maze);
        }
        // (right)
        if (col < maze[0].length - 1) {
            pathrestriction3(row,col + 1, p + "R", maze);
        }
        // (up)
        if (row > 0) {
            pathrestriction3(row-1,col,p+"U",maze);
        }
        // (left)
        if (col > 0) {
            pathrestriction3(row,col-1,p+"L",maze);
        }

        maze[row][col] = true;
    }
}
