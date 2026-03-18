import java.util.Scanner;

public class WEEK9AND10PROBS {

    // Method to compare two strings using charAt()
    public static boolean compareStrings(String str1, String str2) {
        // If lengths differ, strings are not equal
        if (str1.length() != str2.length()) {
            return false;
        }
        // Compare each character using charAt()
        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take user input for 2 strings using next()
        String str1 = input.next();
        String str2 = input.next();

        // Compare using user-defined charAt() method
        boolean charAtResult = compareStrings(str1, str2);

        // Compare using built-in equals() method
        boolean equalsResult = str1.equals(str2);

        // Display results
        System.out.println("Comparison using charAt() method:  " + charAtResult);
        System.out.println("Comparison using equals() method:  " + equalsResult);
        System.out.println("Both methods give the same result:  " + (charAtResult == equalsResult));

        input.close();
    }
}