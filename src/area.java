public class area {

    static void main(String[] args) {
         int[][] grid = {{1}};
        System.out.println(maxAreaOfIsland(grid));
    }
    public static int maxAreaOfIsland(int[][] grid) {


        int max = 0;

        for (int row = 0; row < grid.length ; row++){
            for (int col = 0; col < grid[0].length  ;col++) {
                if(grid[row][col] == 1){
                    int c = 0;
                    c = path(row,col,grid);
                    max = Math.max(max,c);
                }
            }
        }
        return max;
    }

    static int path(int row, int col,int[][] grid) {

        int c = 0;

        if(grid[row][col] != 1){
            return c;
        }

        grid[row][col] = 0;
        c+=1;

        if(row<grid.length-1){
            c = c + path(row+1,col,grid);
        }
        if(col<grid[0].length-1){
            c = c +path(row,col+1,grid);
        }
        if(row>0){
            c = c +path(row-1,col,grid);
        }
        if(col>0){
            c = c +path(row,col-1,grid);
        }
       return c;
    }
}
