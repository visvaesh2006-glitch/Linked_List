public class upath3 {

    static void main(String[] args) {


        int[][] grid = {{1,0,0},
                        {0,0,0},
                        {0,2,-1}};
        System.out.println(uniquePathsIII(grid));
    }

    public static int uniquePathsIII(int[][] grid) {

        int neg = 0;
        int i = 0;
        int j = 0;
        for (i = 0; i < grid.length ; i++) {
            for (j = 0; j < grid[0].length ; j++) {
                if(grid[i][j] == -1){
                    neg+=1;
                }
            }
        }

        int stop = (i*j) - neg ;
        int tot = 0;

        for (int row = 0; row < grid.length ; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                 if(grid[row][col] == 1){
                     return helper(row,col,grid,stop-1,tot);
                 }
            }
        }
       return 0;
    }

    static int helper(int row, int col, int[][] grid, int stop, int tot) {

        if(grid[row][col] == -1){
            return 0;
        }

        int ans = 0;

     if(grid[row][col] == 2 && tot == stop){
         return 1;
     }

     if(grid[row][col] == 2){
         return 0;
     }

     if(grid[row][col] == 3){
         grid[row][col] = 0;
         return 0;
     }

     tot+=1;
     grid[row][col] = 3;

     if(row< grid.length-1 && (grid[row+1][col] == 0 || grid[row+1][col] == 2) ){
         ans = ans +  helper(row+1,col,grid,stop,tot);
     }

     if(col < grid[0].length-1  && ( grid[row][col+1] == 0 || grid[row][col+1] == 2)){
         ans = ans +  helper(row,col+1,grid,stop,tot);
     }

     if(row > 0 && (grid[row-1][col] == 0 || grid[row-1][col] == 2)){
         ans = ans +  helper(row-1,col,grid,stop,tot);
     }

     if(col > 0 && (grid[row][col-1] == 0 || grid[row][col-1] == 2)){
         ans = ans +  helper(row,col-1,grid,stop,tot);
     }

     grid[row][col] = 0;
     return ans;
    }
}
