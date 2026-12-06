package collections.queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeDemo {
    static void main() {

        // last in, last out
        Deque<String> undo = new ArrayDeque<>();

        undo.push("Add Mouse");
        undo.push("Add Keyboard");
        undo.push("Add Coupon");

        System.out.println("Undo: " + undo.pop());
        System.out.println("Undo: " + undo.pop());
        System.out.println("Left: " + undo);

        undo.forEach(d -> System.out.println("* " + d));
    }
}
