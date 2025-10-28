package DataStructures;
import java.util.*;
public class StackImplementation {
    public static void main(String[] args) {
        Stack<String> pringles = new Stack<>();

        pringles.push("Chips1");
        pringles.push("Chips2");
        pringles.push("Chips3");
        pringles.push("Chips4");

        System.out.println("Stack elements: ");
        for(String str: pringles){
            System.out.println(str);
        }

        System.out.println("I ate " + pringles.pop());

        System.out.println("Stack elements: ");
        for(String str: pringles){
            System.out.println(str);
        }
        System.out.println("Next one is " + pringles.peek());
        System.out.println(pringles.isEmpty());


    }
}
