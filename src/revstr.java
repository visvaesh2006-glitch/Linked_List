public class revstr {

    static void main(String[] args) {

        System.out.println(reverseOnlyLetters("ab-cd"));
    }

    public static String reverseOnlyLetters(String s) {

        char[] arr = s.toCharArray();

        int start = 0;
        int end = arr.length - 1;
        boolean first = false;
        boolean last = false;



            while (start <= end) {

                first = (arr[start] >= 65 && arr[start] <= 90) || (arr[start] >= 97 && arr[start] <= 122);
                last = (arr[end] >= 65 && arr[end] <= 90) || (arr[end] >= 97 && arr[end] <= 122);


                if(first && last){
                    char ch  = arr[start];
                    arr[start] = arr[end];
                    arr[end] = ch;

                    start+=1;
                    end-=1;
                }

                if(!first){   // if first is false
                   start+=1;
                }

                if(!last){
                    end-=1;
                }

            }

            // convert char array to String
            String ans = String.valueOf(arr);
            return ans;
    }
}
