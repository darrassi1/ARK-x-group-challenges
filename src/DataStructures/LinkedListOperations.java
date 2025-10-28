package DataStructures;
import java.util.*;
public class LinkedListOperations {
    public static void main(String[] args) {
        LinkedList <String> casa = new LinkedList<>();
        casa.add("Raja");
        casa.add("Wydad");
        casa.add("tas");

        System.out.println(casa);

        casa.remove("tas");
        System.out.println(casa);
        System.out.println("the size is: " + casa.size());

        Collections.reverse(casa);

        System.out.println("reversed: " + casa);

    }
}
