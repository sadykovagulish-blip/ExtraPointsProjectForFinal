import java.io.PrintStream;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        String[] words = new String[]{"JAVA", "LINEAR", "CALCULUS", "RUSSIAN", "ENGLISH"};
        Random name = new Random();
        int randomIndex = name.nextInt(words.length);
        String secretWords = words[randomIndex];
        boolean[] revealed = new boolean[secretWords.length()];
        int score = 0;
        int attempts = 6;
        Scanner scanner = new Scanner(System.in);
        boolean isWon = false;
        String guessedLetters = "";

        while (attempts > 0 && !isWon) {
            System.out.print("Word: ");

            for (int i = 0; i < secretWords.length(); ++i) {
                if (revealed[i]) {
                    PrintStream var10000 = System.out;
                    char var10001 = secretWords.charAt(i);
                    var10000.print(var10001 + " ");
                } else {
                    System.out.print("_ ");
                }
            }

            System.out.println();
            System.out.println("Attempts: " + attempts);
            System.out.println("Score " + score);
            System.out.println("Try to guess a letter(it have to be capital)");
            String yourLetter = scanner.next();
            if (yourLetter.length() == 1 && yourLetter.charAt(0) >= 'A' && yourLetter.charAt(0) <= 'Z') {
                if (guessedLetters.contains(yourLetter)) {
                    System.out.println("Please try another letter.You have already entered this letter");
                } else {
                    guessedLetters = guessedLetters + yourLetter;
                    boolean found = false;

                    for (int i = 0; i < secretWords.length(); ++i) {
                        if (secretWords.charAt(i) == yourLetter.charAt(0)) {
                            revealed[i] = true;
                            score += 10;
                            found = true;
                        }
                    }

                    if (found) {
                        System.out.println("Correct");
                    } else {
                        --attempts;
                        System.out.println("Wrong letter try again.You have: " + attempts + "attempts");
                    }

                    boolean allOpen = true;

                    for (int i = 0; i < revealed.length; ++i) {
                        if (!revealed[i]) {
                            allOpen = false;
                            break;
                        }
                    }

                    if (allOpen) {
                        isWon = true;
                    }
                }
            } else {
                System.out.println("Input Error.Please try again");
            }
        }

        if (isWon) {
            System.out.println("Congratulations.You won this game(and waste your time.Here is your secret word:" + secretWords);
            System.out.println(" Here are your scores:" + score);
        } else {
            System.out.println("You lost this game.Here is your secret word" + secretWords);
            System.out.println(" Here are your scores:" + score);
        }

    }
}

