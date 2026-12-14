import java.util.Locale;

/** A command-line walkthrough of standard Roman numerals from 1 to 3999. */
public class RomanTrace {
    private static final String[] SYMBOLS =
        {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
    private static final int[] VALUES =
        {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};

    static String encode(int number) {
        if (number < 1 || number > 3999) {
            throw new IllegalArgumentException("Enter a number from 1 to 3999.");
        }
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < VALUES.length; i++) {
            while (number >= VALUES[i]) {
                result.append(SYMBOLS[i]);
                number -= VALUES[i];
            }
        }
        return result.toString();
    }

    static int decode(String roman, boolean trace) {
        if (roman.isEmpty() || !roman.matches("M{0,3}(CM|CD|D?C{0,3})(XC|XL|L?X{0,3})(IX|IV|V?I{0,3})")) {
            throw new IllegalArgumentException("Use standard numerals, e.g. IV, XIV or MCMXCIV.");
        }
        int total = 0;
        int right = 0;
        for (int i = roman.length() - 1; i >= 0; i--) {
            char symbol = roman.charAt(i);
            int value = switch (symbol) {
                case 'I' -> 1;
                case 'V' -> 5;
                case 'X' -> 10;
                case 'L' -> 50;
                case 'C' -> 100;
                case 'D' -> 500;
                case 'M' -> 1000;
                default -> throw new IllegalArgumentException("Unknown Roman symbol");
            };
            // When the next symbol to the right is larger, subtract this one.
            int change = value < right ? -value : value;
            total += change;
            if (trace) {
                System.out.printf("%c  %+5d  -> %d%n", symbol, change, total);
            }
            right = value;
        }
        return total;
    }

    private static void selfTest() {
        if (decode("MCMXCIV", false) != 1994 || !encode(49).equals("XLIX")) {
            throw new AssertionError("Reference examples failed");
        }
        for (int n = 1; n <= 3999; n++) {
            if (decode(encode(n), false) != n) {
                throw new AssertionError("Round trip failed for " + n);
            }
        }
        for (String bad : new String[]{"", "IIII", "VX", "IC", "MMMM", "ABC"}) {
            try {
                decode(bad, false);
                throw new AssertionError("Unexpectedly accepted " + bad);
            } catch (IllegalArgumentException expected) {
                // The input was rejected as intended.
            }
        }
        System.out.println("Passed 3999 round trips, 2 reference examples and 6 invalid inputs.");
    }

    public static void main(String[] args) {
        if (args.length == 1 && args[0].equals("--test")) {
            selfTest();
            return;
        }
        try {
            if (args.length > 1) {
                throw new IllegalArgumentException("Pass one Roman numeral or integer at a time.");
            }
            String input = args.length == 0 ? "XIV" : args[0].trim().toUpperCase(Locale.ROOT);
            if (input.matches("[0-9]{1,4}")) {
                System.out.println(input + " = " + encode(Integer.parseInt(input)));
            } else {
                int result = decode(input, true);
                System.out.println(input + " = " + result);
            }
        } catch (IllegalArgumentException error) {
            System.err.println(error.getMessage());
            System.exit(1);
        }
    }
}
