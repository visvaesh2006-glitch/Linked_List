public class pivot {

    static void main(String[] args) {
        System.out.println(pivotInteger(10));
    }

    public static int pivotInteger(int n) {


        if(n==1){
            return 1;
        }

        int ans = -1;
        int orgsum = 0;

        for (int i = 1; i <= n ; i++) {

            int tempsum = 0;
            int currnum = i;
            orgsum = i*(i+1)/2;
            while(tempsum <= orgsum){

                if(tempsum == orgsum && currnum>n){
                    ans = i;
                    return ans;
                }
               tempsum+=currnum;
               currnum+=1;
            }
        }
        return ans;
    }
}
