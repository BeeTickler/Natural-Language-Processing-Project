import java.util.ArrayList;
import java.util.Scanner;

/**
 * Name Detector NLP Project
 * Detects possible names in user text.
 */
public class MyNLP {

  // REQUIRED ARRAYLISTS
  private ArrayList<String> firstNames;
  private ArrayList<String> lastNames;
  private ArrayList<String> detectedNames;

  private String summary;

  /**
   * Constructor
   * Loads name files
   */
  public MyNLP() {

    TextProcessor firstFile = new TextProcessor("first-names.txt");
    TextProcessor lastFile = new TextProcessor("last-names.txt");

    firstNames = firstFile.textToWords();
    lastNames = lastFile.textToWords();

    detectedNames = new ArrayList<String>();
    summary = "";
  }

  /**
   * Gets text from user
   */
  public void prompt() {

    Scanner input = new Scanner(System.in);

    System.out.println("Welcome to the Name Detector!");
    System.out.println("Enter a sentence:");

    String text = input.nextLine();

    detectNames(text);

    input.close();
  }

  /**
   * NLP Technique:
   * Tokenization + Pattern Matching
   */
  

    public void detectNames(String input) {

  String[] words = input.split(" ");

  for (int i = 0; i < words.length; i++) {

    String current = cleanWord(words[i]);

    // Detect single first name
    if (firstNames.contains(current)) {
      detectedNames.add(current + " (first name)");
    }

    // Detect single last name
    if (lastNames.contains(current)) {
      detectedNames.add(current + " (last name)");
    }

    // Detect full name pair
    if (i < words.length - 1) {

      String next = cleanWord(words[i + 1]);

      if (firstNames.contains(current) &&
          lastNames.contains(next)) {

        detectedNames.add(current + " " + next);
      }
    }
  }

  buildSummary();
}

  /**
   * Removes punctuation
   */
  private String cleanWord(String word) {
    word = word.replaceAll("[^a-zA-Z]", "");
    return capitalize(word);
  }

  /**
   * Capitalizes word
   */
  private String capitalize(String word) {
    if (word.length() == 0) return word;

    return word.substring(0,1).toUpperCase() +
           word.substring(1).toLowerCase();
  }

  /**
   * Builds output summary
   */
  private void buildSummary() {

    summary = "\nDetected Names:\n";

    if (detectedNames.size() == 0) {
      summary += "No names detected.";
    }

    for (String name : detectedNames) {
      summary += name + "\n";
    }
  }

  /**
   * Prints results
   */
  public void printSummary() {
    System.out.println(summary);
  }
}