public class TextReverser {

    public static void main(String[] args) {

        // Large paragraph (100+ characters)
        String paragraph = "Java is a powerful programming language used worldwide. "
                + "It is simple, secure, and extremely versatile for developers.";

        // 1️⃣ Reverse using String concatenation
        String reversedUsingConcat = reverseWithConcatenation(paragraph);

        // 2️⃣ Reverse using StringBuilder reverse()
        String reversedUsingBuilder = reverseWithStringBuilder(paragraph);

        // Output results
        System.out.println("Original Text:\n" + paragraph + "\n");
        System.out.println("Reversed using Concatenation:\n" + reversedUsingConcat + "\n");
        System.out.println("Reversed using StringBuilder:\n" + reversedUsingBuilder);
    }

    // Method 1: Reversing using String concatenation (manual method)
    private static String reverseWithConcatenation(String text) {
        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);  // inefficient but simple
        }
        return reversed;
    }

    // Method 2: Reversing using StringBuilder reverse()
    private static String reverseWithStringBuilder(String text) {
        return new StringBuilder(text).reverse().toString();
    }
}
