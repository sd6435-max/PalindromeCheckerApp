public class UseCase1PalindromeCheckerApp {

    public static void main(String[] args) {

        // Hardcoded string (String Literal)
        String input = "madam";

        // Variable to store result
        boolean isPalindrome = true;

        // Compare characters from both ends
        for (int i = 0; i < input.length() / 2; i++) {

            if (input.charAt(i) != input.charAt(input.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }

        // Conditional Statement (if-else)
        if (isPalindrome) {
            System.out.println(input + " is a palindrome.");
        } else {
            System.out.println(input + " is not a palindrome.");
        }
    }
}