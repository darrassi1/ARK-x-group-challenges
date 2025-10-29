
import java.io.*;
import java.util.ArrayList;
import java.util.List;


class Story implements Serializable {
    private List<Sentence> sentences = new ArrayList<>();

    public void addSentence(String text, String author) {
        Sentence sentence = new Sentence(text, author, sentences.size() + 1);
        sentences.add(sentence);
    }

    public void printStory() {
        for (Sentence s : sentences) {
            System.out.println(s);
        }
    }

    public void saveToTextFile(String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Sentence s : sentences) {
                writer.write(s.toString());
                writer.newLine();
            }
        }
    }

    public void saveToSerializedFile(String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this);
        }
    }

    public static Story loadFromSerializedFile(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (Story) ois.readObject();
        }
    }
}
