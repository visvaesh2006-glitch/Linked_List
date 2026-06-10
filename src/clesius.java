import java.util.Arrays;

public class clesius {

    static void main(String[] args) {
        System.out.println(Arrays.toString(convertTemperature(122.11)));
    }

    public static double[] convertTemperature(double celsius) {
        double[] ans = new double[2];

        ans[0] = celsius + 273.15;
        ans[1] = celsius * 9/5 + 32 ;
        return ans;
    }
}
