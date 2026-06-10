public class obstaclepath {


    static void main(String[] args) {

         int row = 0;
         int col = 0;
         Boolean[][] maze =  {{true,false,true},
                             {true,false,false},
                             {false,true,true}};

         // only right and down
         //pathrestriction1(row,col,"",maze);
         // right,down,diagnol
        pathrestriction2(row,col,"",maze);

    }

    static void pathrestriction2(int row, int col, String p, Boolean[][] maze) {

        if(row == maze.length-1 && col == maze[0].length-1){
            System.out.println(p);
            return;
        }


        if(maze[row][col] == false){
            return;
        }
        //left call (down)
        if(row < maze.length-1) {
            pathrestriction2(row + 1, col,p+"D",maze);
        }
        //right call (right)
        if(col < maze[0].length-1) {
            pathrestriction2(row, col + 1,p+"R",maze);
        }
        if(row < maze.length-1 && col < maze[0].length-1){
            pathrestriction2(row+1,col+1,p+"DI",maze);
        }

    }


    static void pathrestriction1(int row, int col,String p,Boolean[][] maze) {

        if(row == maze.length-1 && col == maze[0].length-1){
            System.out.println(p);
            return;
        }


        if(maze[row][col] == false){
            return;
        }
        //left call (down)
        if(row < maze.length-1) {
            pathrestriction1(row + 1, col,p+"D",maze);
        }
        //right call (right)
        if(col < maze[0].length-1) {
            pathrestriction1(row, col + 1,p+"R",maze);
        }

    }





}
