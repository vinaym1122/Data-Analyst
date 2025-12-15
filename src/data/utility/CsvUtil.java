package data.utility;

public class CsvUtil {

    public static String[] splitCsvLine(String line) {
        return line.split(",");
    }

    public static double parseDouble(String value) {
        return Double.parseDouble(value.trim());
    }
}
