import java.io.IOException;
import java.util.Scanner;

public class CollaborativeStoryteller {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Story story = new Story();

        System.out.println("Welcome to the Collaborative Storyteller!");
        System.out.println("Type 'exit' in text to finish.\n");

        while (true) {
            System.out.print("Enter your name: ");
            String author = sc.nextLine();
            System.out.print("Add a sentence: ");
            String text = sc.nextLine();

            if (text.equalsIgnoreCase("exit")) break;

            story.addSentence(text, author);

            // Save progress to files
            try {
                story.saveToTextFile("story_progress.txt");
                story.saveToSerializedFile("story_data.ser");
            } catch (IOException e) {
                e.printStackTrace();
            }

            System.out.println("✅ Sentence added and story saved!\n");
        }

        System.out.println("\nFinal Story:");
        story.printStory();

        sc.close();
    }
}