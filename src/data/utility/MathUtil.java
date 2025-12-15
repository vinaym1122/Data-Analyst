package data.utility;

public class MathUtil {

    // Calculate Mean (Average)
    public static double mean(double[] values) {
        if (values == null || values.length == 0)
            return 0.0;

        double sum = 0.0;
        for (double v : values) {
            sum += v;
        }
        return sum / values.length;
    }

    // Calculate Sum
    public static double sum(double[] values) {
        double total = 0.0;
        for (double v : values) {
            total += v;
        }
        return total;
    }

    // Calculate Variance
    public static double variance(double[] values) {
        if (values == null || values.length == 0)
            return 0.0;

        double mean = mean(values);
        double temp = 0.0;

        for (double v : values) {
            temp += (v - mean) * (v - mean);
        }

        return temp / values.length;
    }
}
