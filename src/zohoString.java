public class zohoString {


    static void main(String[] args) {

        String s = "BravolovesMangoesanddhonibuysit";
        String[] dictionary = {"dhoni", "Mangoes", "and", "Bravo","loves","buys"};
        System.out.println(wordBreak(s,dictionary));
    }


    public static boolean wordBreak(String s, String[] dictionary) {

           int index = 0;
           String current = "";
           int curr_len = 0;


           while(index<s.length()){
               int innerloop = 0;

               for (int i = 0; i < dictionary.length; i++) {
                    current = dictionary[i];
                    curr_len = current.length();

                    if(index+curr_len<=s.length() && current.equals(s.substring(index,index+curr_len))){
                        index = index+curr_len;
                        innerloop+=1;
                    }
               }
               if(innerloop==0){
                   return false;
               }
           }
           return true;
    }

}
