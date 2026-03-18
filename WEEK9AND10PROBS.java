import java.util.Scanner;

public class WEEK9AND10PROBS {

    public static String getSubstringUsingCharAt(String text, int start, int end) {
        StringBuilder result = new StringBuilder();
        for (int i = start; i < end; i++) {
            result.append(text.charAt(i));
        }
        return result.toString();
    }

    public static boolean compareStrings(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String text  = input.next();
        int start    = input.nextInt();
        int end      = input.nextInt();

        String charAtSubstring = getSubstringUsingCharAt(text, start, end);

        String builtInSubstring = text.substring(start, end);

        boolean areEqual = compareStrings(charAtSubstring, builtInSubstring);

        System.out.println("Substring using charAt():    " + charAtSubstring);
        System.out.println("Substring using substring(): " + builtInSubstring);
        System.out.println("Both substrings are equal:   " + areEqual);

        input.close();
    }
}