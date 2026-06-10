package polymorphism;

import java.util.ArrayList;
import java.util.Arrays;

public class trianglec {


    static void main(String[] args) {
        int[] arr = {2, 2, 0, 4, 0, 8};
        System.out.println(modifyAndRearrangeArr(arr));

    }

    static ArrayList<Integer> modifyAndRearrangeArr(int arr[]) {

           ArrayList<Integer> mod = new ArrayList<>();

           for (int i = 0; i < arr.length-1 ; i++) {
                if(arr[i] == arr[i+1]){
                    arr[i] = arr[i]*2;
                    arr[i+1] = 0;
                }
           }

           // move zeroes to end
          int count = 0;
          for (int i = 0; i < arr.length; i++) {
                 if(arr[i]!=0){
                     int temp = arr[i];
                     arr[i] = arr[count];
                     arr[count] = temp;
                     count+=1;
                 }
          }


          for(int i = 0; i < arr.length; i++) {
                 mod.add(arr[i]);
          }

        return mod;
    }



}

