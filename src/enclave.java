public class enclave {

    static void main(String[] args) {

        int[][] grid = {{0,0,0,0,0},
                        {0,1,1,1,0},
                        {0,1,0,1,0},
                        {0,1,1,1,0},
                        {0,0,0,1,0}};
        System.out.println(numEnclaves(grid));
    }

    public static int numEnclaves(int[][] grid) {

        int ans = 0;
        for (int row = 0; row < grid.length ; row++) {
            for (int col = 0; col < grid[0].length ; col++) {
                if(grid[row][col] == 1){
                    ans = ans + helper(row,col,grid);
                }
            }
        }
        return ans;
    }

    static int helper(int row, int col, int[][] grid) {

        int ans = 0;
        int temp = 0;
        boolean out = true;

        if(grid[row][col] == 0){
            return 1;
        }

        grid[row][col] = 0;

        if(out = row < grid.length-1)
        {
            temp = temp + helper(row+1,col,grid);

        }

        if(out = col < grid[0].length-1)
        {
            temp = temp +helper(row,col+1,grid);
        }

        if(out = row>0)
        {
            temp = temp +helper(row-1,col,grid);
        }

        if(out = col>0)
        {
            temp = temp +helper(row,col-1,grid);
        }


        if(!out){
           return 0;
        }
        if(temp == 4) {
            ans = ans + 1;
            return ans;
        }
       return 0;
    }
}
