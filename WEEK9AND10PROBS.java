import java.util.Scanner;

public class WEEK9AND10PROBS {

    public static char[] getCharacters(String text) {
        char[] chars = new char[text.length()];
        for (int i = 0; i < text.length(); i++) {
            chars[i] = text.charAt(i);
        }
        return chars;
    }

    public static boolean compareCharArrays(char[] arr1, char[] arr2) {
        if (arr1.length != arr2.length) {
            return false;
        }
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String text = input.next();

        char[] userDefinedChars = getCharacters(text);

        char[] builtInChars = text.toCharArray();

        boolean areEqual = compareCharArrays(userDefinedChars, builtInChars);

        System.out.print("Characters using user-defined method: ");
        for (char c : userDefinedChars) { System.out.print(c + " "); }
        System.out.println();

        System.out.print("Characters using toCharArray():       ");
        for (char c : builtInChars) { System.out.print(c + " "); }
        System.out.println();

        System.out.println("Both arrays are equal: " + areEqual);

        input.close();
    }
}