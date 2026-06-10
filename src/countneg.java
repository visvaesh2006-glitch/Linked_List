public class countneg {

    static void main() {

        int[][] grid = {{5,1,0}};
        System.out.println(countNegatives(grid));
    }

    public static int countNegatives(int[][] grid) {
        int max = grid[0].length;
        return findans(grid, 0, 0, 0,max);

    }

    static int findans(int[][] grid, int row, int col, int c,int max) {
        if(row == grid.length) {
            return c;
        }
        if(col == max) {
            return findans(grid,row+1,0,c,max);
        }
        else if(grid[row][col] < 0){
            return findans(grid,row,col+1,c+1,max);
        }
        else{
            return findans(grid,row,col+1,c,max);
        }

    }
}