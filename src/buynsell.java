import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class buynsell {

    static void main(String[] args) {
        int[] prices = {2};
        System.out.println(maxProfit(prices));
    }


    static int maxProfit(int[] prices) {

        int max = 0;
        int cp = 0;
        int sp = 0;
        int profit = 0;
        int count = Integer.MAX_VALUE;

        for (int i = 0; i < prices.length - 1; i++) {

            if (prices[i] < count) {
                cp = prices[i];
                for (int j = i + 1; j < prices.length; j++) {
                    sp = prices[j];
                    profit = sp - cp;
                    max = Math.max(profit, max);
                }
                count = prices[i];
            }
        }
        return max;
    }
}