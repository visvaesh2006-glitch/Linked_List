public class robotorigin {

    static void main(String[] args) {

        System.out.println(judgeCircle("RRLL"));

    }

    public static boolean judgeCircle(String moves) {

        boolean ans = false;
        int up = 0;
        int right = 0;
        int down = 0;
        int left = 0;

        for (int i = 0; i < moves.length() ; i++) {

            if( moves.charAt(i) == 'U'){
                up+=1;
            }
            if( moves.charAt(i) == 'R'){
                right+=1;
            }
            if( moves.charAt(i) == 'D'){
                down+=1;
            }
            if( moves.charAt(i) == 'L'){
                left+=1;
            }
        }

       if((up == down && up>0 && down>0) || (right == left && right>0 && left>0)){
           ans = true;
       }

       if(((up!=down || down!=up) && right==left) || ((right!=left || left!=right)&& down==up))
        {
           ans = false;
       }
      return ans;
    }
}

