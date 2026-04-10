import java.io.*;
import java.util.*;

public class Hangman {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Load words from file
        ArrayList<String> words = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("words.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                words.add(line.trim());
            }
        } catch (IOException e) {
            System.out.println("Error reading words.txt: " + e.getMessage());
            return;
        }
        
        // Picking random word
        Random random = new Random();
        String secretWord = words.get(random.nextInt(words.size())).toLowerCase();
        
        // Game variables
        ArrayList<Character> guessed = new ArrayList<>();
        int attemptsLeft = 6;
        
        System.out.println("-- Welcome to Hangman --");
        
        //  Main game loop
        while (attemptsLeft > 0) {
            // Show current word with blanks
            System.out.print("\nWord: ");
            boolean won = true;
            for (int i = 0; i < secretWord.length(); i++) {
                char letter = secretWord.charAt(i);
                if (guessed.contains(letter)) {
                    System.out.print(letter);
                } else {
                    System.out.print("_");
                    won = false;
                }
            }
            System.out.println();
            
            // Check if player won
            if (won) {
                System.out.println("\nCongratulations! You guessed the word: " + secretWord);
                break;
            }
            
            // Show game status
            System.out.println("Guessed letters: " + guessed);
            System.out.println("Attempts left: " + attemptsLeft);
            
            // Get player's guess
            System.out.print("Guess a letter: ");
            String guess = input.next().toLowerCase();
            char letter = guess.charAt(0);
            
            // Check if already guessed
            if (guessed.contains(letter)) {
                System.out.println("You have already guessed that letter!");
                continue;
            }
            
            // Add to guessed list
            guessed.add(letter);
            
            // Check if correct
            if (secretWord.indexOf(letter) >= 0) {
                System.out.println("Correct!");
            } else {
                System.out.println("Incorrect!");
                attemptsLeft--;
            }
        }
        
        // Game over message
        if (attemptsLeft == 0) {
            System.out.println("\nGame Over! The word was: " + secretWord);
        }
        
        // Get player name and save score
        System.out.print("\nEnter your name: ");
        input.nextLine(); // Clear buffer
        String name = input.nextLine();
        
        // Write score to file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("highscores.txt", true))) {
            bw.write(name + "," + attemptsLeft);
            bw.newLine();
            System.out.println("Score saved!");
        } catch (IOException e) {
            System.out.println("Error saving score: " + e.getMessage());
        }
        
        // Display high scores
        System.out.println("\n-- HIGH SCORES --");
        try (BufferedReader reader = new BufferedReader(new FileReader("highscores.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                System.out.println(parts[0] + " - " + parts[1] + " attempts remaining");
            }
        } catch (IOException e) {
            System.out.println("No high scores yet.");
        }
        
        // Check if file exists
        File scoresFile = new File("highscores.txt");
        if (scoresFile.exists()) {
            System.out.println("\nHigh scores file size: " + scoresFile.length() + " bytes");
        }
    }
}
