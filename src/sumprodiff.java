public class sumprodiff {
    static void main(String[] args) {
        System.out.println(subtractProductAndSum(4421));
    }

    public static int subtractProductAndSum(int n) {

        int sum = 0;
        int prod = 1;

        while(n>0){
            int lastnum = n%10;
            sum = sum + lastnum;
            prod = prod * lastnum;
            n = n/10;
        }
        return prod-sum;
    }
}
