# Text-Toolkit
import java.util.Scanner;


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.Words 2.Vowels 3.Reverse 4.Palindrome 5.LongestWord 6.MaxVowelWord 7.RevPalindrome 8.Quit");
            System.out.print("Choice: ");
            int ch;
            try {
                ch = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
                continue;
            }
            if (ch == 8) break;
            if (ch < 1 || ch > 8) {
                System.out.println("Out of range.");
                continue;
            }

            System.out.print("Text: ");
            String s = sc.nextLine();
            String trimmed = s.trim();
            String[] words = trimmed.isEmpty() ? new String[0] : trimmed.split("\\s+");

            if (ch == 1) {
                System.out.println("Words: " + words.length);
            } else if (ch == 2) {
                System.out.println("Vowels: " + vowels(s));
            } else if (ch == 3) {
                System.out.println("Reversed: " + new StringBuilder(s).reverse());
            } else if (ch == 4) {
                String c = clean(s).toLowerCase();
                System.out.println("Palindrome: " + (!c.isEmpty() && c.equals(new StringBuilder(c).reverse().toString())));
            } else if (ch == 5) {
                String best = "";
                for (String w : words) {
                    String cw = clean(w);
                    if (cw.length() > best.length()) best = cw;
                }
                System.out.println("Longest word: " + best + " (" + best.length() + ")");
            } else if (ch == 6) {
                String best = "";
                int maxV = -1;
                for (String w : words) {
                    String cw = clean(w);
                    int v = vowels(cw);
                    if (v > maxV) {
                        maxV = v;
                        best = cw;
                    }
                }
                System.out.println("Max vowel word: " + best + " (" + maxV + ")");
            } else if (ch == 7) {
                String rev = new StringBuilder(s).reverse().toString();
                String cr = clean(rev).toLowerCase();
                boolean isPal = !cr.isEmpty() && cr.equals(new StringBuilder(cr).reverse().toString());
                System.out.println("Reversed: " + rev);
                System.out.println("Palindrome after reverse: " + isPal);
            }
        }
        sc.close();
    }

    static String clean(String s) {
        return s.replaceAll("[^A-Za-z0-9]", "");
    }

    static int vowels(String s) {
        int c = 0;
        for (char ch : s.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(ch) != -1) c++;
        }
        return c;
    }
}
