package DataStructures;
import java.util.*;

public class ListManipulation {
    public static void main(String[] args) {
        ArrayList<String> t9adiya = new ArrayList<>();
        t9adiya.add("eggs");
        t9adiya.add("les couches 8");
        t9adiya.add(0, "juice");
        t9adiya.remove(0);

        System.out.println(t9adiya);
        System.out.println(t9adiya.contains("eggs"));
    }
    }
