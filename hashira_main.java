import java.math.BigInteger;
import java.util.*;
import java.util.regex.*;

public class hashira_main {

    private static BigInteger convertToDecimal(String value, int base) {
        return new BigInteger(value, base);
    }

    private static BigInteger interpolate(List<Integer> x, List<BigInteger> y, int targetX) {
        BigInteger result = BigInteger.ZERO;
        for (int i = 0; i < x.size(); i++) {
            BigInteger term = y.get(i);
            for (int j = 0; j < x.size(); j++) {
                if (i != j) {
                    BigInteger numerator = BigInteger.valueOf(targetX - x.get(j));
                    BigInteger denominator = BigInteger.valueOf(x.get(i) - x.get(j));
                    term = term.multiply(numerator).divide(denominator);
                }
            }
            result = result.add(term);
        }
        return result;
    }

    private static BigInteger solve(String input) {
        input = input.replaceAll("[\\n\\r\\t ]", "");
        Matcher nMatch = Pattern.compile("\"n\":(\\d+)").matcher(input);
        Matcher kMatch = Pattern.compile("\"k\":(\\d+)").matcher(input);
        int n = nMatch.find() ? Integer.parseInt(nMatch.group(1)) : 0;
        int k = kMatch.find() ? Integer.parseInt(kMatch.group(1)) : 0;

        Map<Integer, BigInteger> map = new TreeMap<>();
        
        Pattern entryPattern = Pattern.compile("\"(\\d+)\":\\{\"base\":\"(\\d+)\",\"value\":\"([0-9a-zA-Z]+)\"}");
        Matcher m = entryPattern.matcher(input);

        while (m.find()) {
            int key = Integer.parseInt(m.group(1));
            int base = Integer.parseInt(m.group(2));
            String val = m.group(3);
            map.put(key, convertToDecimal(val, base));
        }
        
        List<Integer> x = new ArrayList<>();
        List<BigInteger> y = new ArrayList<>();
        int count = 0;
        int missingX = -1;

        for (int key : map.keySet()) {
            if (count < k) {
                x.add(key);
                y.add(map.get(key));
                count++;
            } else {
                missingX = key;
            }
        }

        return interpolate(x, y, missingX);
    }

    public static void main(String[] args) {

        String test1 = "{"
            + "\"keys\": {\"n\": 4, \"k\": 3},"
            + "\"1\": {\"base\": \"10\", \"value\": \"4\"},"
            + "\"2\": {\"base\": \"2\", \"value\": \"111\"},"
            + "\"3\": {\"base\": \"10\", \"value\": \"12\"},"
            + "\"6\": {\"base\": \"4\", \"value\": \"213\"}"
            + "}";

        String test2 = "{"
            + "\"keys\": {\"n\": 10, \"k\": 7},"
            + "\"1\": {\"base\": \"6\", \"value\": \"13444211440455345511\"},"
            + "\"2\": {\"base\": \"15\", \"value\": \"aed7015a346d635\"},"
            + "\"3\": {\"base\": \"15\", \"value\": \"6aeeb69631c227c\"},"
            + "\"4\": {\"base\": \"16\", \"value\": \"e1b5e05623d881f\"},"
            + "\"5\": {\"base\": \"8\", \"value\": \"316034514573652620673\"},"
            + "\"6\": {\"base\": \"3\", \"value\": \"2122212201122002221120200210011020220200\"},"
            + "\"7\": {\"base\": \"3\", \"value\": \"20120221122211000100210021102001201112121\"},"
            + "\"8\": {\"base\": \"6\", \"value\": \"20220554335330240002224253\"},"
            + "\"9\": {\"base\": \"12\", \"value\": \"45153788322a1255483\"},"
            + "\"10\": {\"base\": \"7\", \"value\": \"1101613130313526312514143\"}"
            + "}";

        System.out.println("Output for TestCase 1: " + solve(test1));
        System.out.println("Output for TestCase 2: " + solve(test2));
    }
}
