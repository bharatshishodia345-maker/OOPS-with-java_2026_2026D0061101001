import java.util.*;
public class Stack_Undo {
    public static void main(String[] args) {
        Stack<String> undo = new Stack<>();
        undo.push("write");
        undo.push("Copy");
        undo.push("Paste");
        
        System.out.println("Top : " + undo.peek());
        System.out.println("Undo : " + undo.pop());
        System.out.println("Stack : " + undo);
    }
}
