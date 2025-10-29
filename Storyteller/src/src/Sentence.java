import java.io.Serializable;

public class Sentence implements Serializable {

    private String text;
    private String author;
    private int order;

    public Sentence(String text, String author, int order) {
        this.text = text;
        this.author = author;
        this.order = order;
    }

    public String getText() { return text; }
    public String getAuthor() { return author; }
    public int getOrder() { return order; }

    @Override
    public String toString() {
        return order + ". " + author + ": " + text;
    }
}

