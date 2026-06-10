import java.util.Arrays;

public class flood {
    static void main(String[] args) {

       int[][] image = {{1,1,1,1,1}};
        floodFill(image,0,2,7);
        for(int[] arr : image){
            System.out.println(Arrays.toString(arr));
        }
    }


    public static int[][] floodFill(int[][] image, int sr, int sc, int color) {

         int org = image[sr][sc];
         path(image,sr,sc,color,org);
         return image;
    }

    static void path(int[][] image, int sr, int sc, int color, int org) {

     if(image[sr][sc]!=org || image[sr][sc] == color){
         return;
     }

     image[sr][sc] = color;

     if(sr<image.length-1){
         path(image,sr+1,sc,color,org);
     }

     if(sc<image[0].length-1){
            path(image,sr,sc+1,color,org);
     }

     if(sr>0){
            path(image,sr-1,sc,color,org);
     }

     if(sc>0){
            path(image,sr,sc-1,color,org);
     }

    }
}
