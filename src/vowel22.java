import java.io.*;
import java.util.*;



public class vowel22 {



        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = "This a wrong one";                                 //sc.nextLine();
            String out = "";

            for(int i=0 ; i<str.length() ; i++){
                char ch = str.charAt(i);

                if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
                    continue;
                }
                out = out + ch;
            }
            System.out.println(out);
        }
    }

