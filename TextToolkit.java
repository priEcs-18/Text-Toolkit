import java.util.Scanner;

public class TextToolkit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Text Toolkit ---");
            System.out.println("1. Word Count");
            System.out.println("2. Vowel Count");
            System.out.println("3. Reverse Sentence");
            System.out.println("4. Palindrome Check");
            System.out.println("5. Longest Word");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            String choice = sc.nextLine().trim();
            if (choice.equals("6")) break;

            System.out.print("Enter text: ");
            String text = sc.nextLine();

            switch (choice) {
                case "1" -> System.out.println("Words: " + countWords(text));
                case "2" -> System.out.println("Vowels: " + countVowels(text));
                case "3" -> System.out.println("Reversed: " + new StringBuilder(text).reverse());
                case "4" -> System.out.println("Palindrome: " + isPalindrome(text));
                case "5" -> System.out.println("Longest Word: " + longestWord(text));
                default -> System.out.println("Invalid option");
            }
        }
        sc.close();
    }

    static int countWords(String s) {
        String trimmed = s.trim();
        return trimmed.isEmpty() ? 0 : trimmed.split("\\s+").length;
    }

    static int countVowels(String s) {
        int count = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) != -1) count++;
        }
        return count;
    }

    static boolean isPalindrome(String s) {
        String clean = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        return clean.equals(new StringBuilder(clean).reverse().toString());
    }

    static String longestWord(String s) {
        String[] words = s.trim().split("\\s+");
        String best = "";
        for (String w : words) {
            String clean = w.replaceAll("[^a-zA-Z0-9]", "");
            if (clean.length() > best.length()) best = clean;
        }
        return best;
    }
}