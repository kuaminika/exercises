package zigzag;
public class Driver {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String result = solution.convert("PAYPALISHIRING", 4);
        System.out.println(result);
         result = solution.convert("AB", 1);
        System.out.println(result);

         String[][] tests = {
            {"PAYPALISHIRING", "3", "PAHNAPLSIIGYIR"},
            {"PAYPALISHIRING", "4", "PINALSIGYAHRPI"},
            {"ABCDE", "4", "ABCED"},
            {"AB", "2", "AB"},
            {"A", "1", "A"},
            {"ABCD", "3", "ABDC"}
        };

        for (String[] test : tests) {
            String input = test[0];
            int rows = Integer.parseInt(test[1]);
            String expected = test[2];

            String actual = solution.convert(input, rows);

            System.out.println("Input:    " + input);
            System.out.println("Rows:     " + rows);
            System.out.println("Expected: " + expected);
            System.out.println("Actual:   " + actual);
            System.out.println("Result:   " +
                (expected.equals(actual) ? "PASS" : "FAIL"));

            System.out.println("-------------------------");
        }
    }
}