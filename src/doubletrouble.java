import java.util.Scanner;
import java.io.*;
import java.util.*;

public class doubletrouble {



        public static void main(String[] args) {
           // Scanner sc = new Scanner(System.in);
           // int n = sc.nextInt();
            int[] arr = {7,4,3,2,2};


            for(int i=0 ; i<arr.length-1 ; i++){
                if(arr[i]==arr[i+1]){
                    arr[i] = arr[i]*2;
                    arr[i+1] = 0;
                }
            }

            int nz = 0;
            int z = 0;

            while( nz<arr.length ){

                if(arr[z]!=0){
                    z+=1;
                }

                if(arr[nz]==0){
                    nz+=1;
                }

                if(arr[z] == 0 && arr[nz]!=0 && z<nz){
                    int temp = arr[z];
                    arr[z] = arr[nz];
                    arr[nz] = temp;
                    z+=1;
                    nz+=1;
                }


            }

            for(int i=0 ;i<arr.length ;i++){
                System.out.print(arr[i]+" ");
            }
        }
    }


