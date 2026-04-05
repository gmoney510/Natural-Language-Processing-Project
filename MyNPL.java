import java.util.ArrayList;
import java.util.Scanner;

public class MyNLP {

  // TODO: Create 1-2 meaningful ArrayList 
  private ArrayList<String> uniqueWords;
  private ArrayList<Integer> uniqueWordCounts;
  
  // TODO: assigned initial values for your instance variables
  public MyNLP() {
    uniqueWords = new ArrayList<String>();
  uniqueWordCounts = new ArrayList<Integer>();
}
  
  /**
   * Returns a ArrayList of words separated by spaces
   * @param userInput user typed sentence collected by Scanner
   * @return an ArrayList of individual words as Strings
   */
  public ArrayList<String> parseUserInput(String userInput) {
    ArrayList<String> wordsList = new ArrayList<String>();
    for (String word : userInput.split(" ")) {
      wordsList.add(word);
    }
    return wordsList;
  }

  /**
   * TODO: what methods do I need to make to analyse the text data stored in the ArrayList(s)?? 
   */

  public ArrayList<String> createUniqueWordList(ArrayList<String> allWords) {
  ArrayList<String> unique = new ArrayList<String>();

  for (String word : allWords) {
    word = word.toLowerCase(); // normalize text (important NLP step)

    if (!unique.contains(word)) {
      unique.add(word);
    }
  }

  return unique;

  }

  public ArrayList<Integer> createUniqueWordCounts(ArrayList<String> allWords) {
 ArrayList<Integer> counts = new ArrayList<Integer>();

  for (String uniqueWord : uniqueWords) {
    int count = 0;

    for (String word : allWords) {
      if (word.toLowerCase().equals(uniqueWord)) {
        count++;
      }
    }

    counts.add(count);
  }

  return counts;
    
  }


  
  /**
   * Javadoc example
   * @param parameter1 the first parameter
   * @return what is returned from this method
   */

   /**
   * Prompt user to collect input for NLP analysis
   */
  public void prompt() {
    Scanner input = new Scanner(System.in);

    System.out.println("Welcome to my app!");
    System.out.print("> ");
    
    String userInput = input.nextLine();
    ArrayList<String> userWords = parseUserInput(userInput);
    
    uniqueWords = createUniqueWordList(userWords);
    uniqueWordCounts = createUniqueWordCounts(userWords);
    
    // TODO: use ArrayLists to proccess text data if using prompt
    printSummary();
    System.out.println("\nGoodbye!");
    input.close();
  }
  
  /**
   * Prints the summary of my NLP project
   */
  public void printSummary() {
    System.out.println("\nHere are the words from your sentence and how many times they appeared...");
for (int i = 0; i < uniqueWords.size(); i++) {
    System.out.println(uniqueWords.get(i) + ": " + uniqueWordCounts.get(i));
    // print out all the unique words and how many times they were counted
    // Example
    // hello: 3
    // how: 1
    // are: 1
    // you: 1
    
  }
  }
}