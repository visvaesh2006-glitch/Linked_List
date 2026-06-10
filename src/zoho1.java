import java.util.ArrayList;
import java.util.List;

public class zoho1 {

    static void main(String[] args) {

        int[][] matrix = {{1,2,3,4},
                          {5,6,7,8},
                          {9,10,11,12},
                          {13,14,15,16},
                          {17,18,19,20},
                          {21,22,23,24}};
        System.out.println(spiralOrder(matrix));
    }

    public static List<Integer> spiralOrder(int[][] matrix) {
        return helper(matrix,0,0);
    }


    static List<Integer> helper(int[][] matrix, int row, int col) {
        List<Integer> arr = new ArrayList<>();


        if(matrix[row][col] == 0){
            return arr;
        }

        arr.add(matrix[row][col]);
        matrix[row][col] = 0;


        if(col < matrix[0].length-1){
            arr.addAll(helper(matrix,row,col+1));
        }

        if(row < matrix.length-1){
            arr.addAll(helper(matrix,row+1,col));
        }

        if(col>0){
            arr.addAll(helper(matrix,row,col-1));
        }

        if(row>0){
            arr.addAll(helper(matrix,row-1,col));
        }

        return arr;
    }

}
