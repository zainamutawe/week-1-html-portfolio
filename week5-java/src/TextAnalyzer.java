import java.util.Scanner;

public class
TextAnalyzer {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== Text Analyzer ===");

        String text;

        while (true) {
            System.out.print("Enter a text to analyze: ");
            text = input.nextLine();

            if (text.trim().isEmpty()) {
                System.out.println("Invalid input! Please enter some text.");
            } else {
                break;
            }
        }

        int totalCharacters = text.length();
        int letters = 0;
        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int spaces = 0;
        int specialCharacters = 0;

        String vowelsList = "aeiou";

        for (int i = 0; i < text.length(); i++) {

            char character = text.charAt(i);

            if (Character.isLetter(character)) {
                letters++;

                if (vowelsList.indexOf(
                        Character.toLowerCase(character)) != -1) {
                    vowels++;
                } else {
                    consonants++;
                }

            } else if (Character.isDigit(character)) {
                digits++;

            } else if (Character.isWhitespace(character)) {
                spaces++;

            } else {
                specialCharacters++;
            }
        }

        String trimmedText = text.trim();
        int words = trimmedText.split("\\s+").length;

        System.out.println("\n===== Analysis Results =====");

        System.out.println("Original Text: " + text);
        System.out.println("Total Characters: " + totalCharacters);
        System.out.println("Words: " + words);
        System.out.println("Letters: " + letters);
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Digits: " + digits);
        System.out.println("Spaces: " + spaces);
        System.out.println("Special Characters: " + specialCharacters);

        input.close();
    }
}