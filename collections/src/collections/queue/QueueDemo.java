package collections.queue;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class QueueDemo {
    static void main() {

        // first in, first out
        Queue<String> tickets = new ArrayDeque<>();
        tickets.offer("Payment failed");
        tickets.offer("Card blocked");
        tickets.offer("Wrong balance");

        System.out.println("Next: " + tickets.peek());

        while (!tickets.isEmpty()) {
            System.out.println("Handling: " + tickets.poll());
        }
        System.out.println("Next: " + tickets.peek());


        Queue<String> letters = new ArrayBlockingQueue<>(2);
        letters.offer("A");
        letters.offer("B");
        letters.offer("C");
        System.out.println("Letter size: " + letters.size());

        letters.add("D");
    }
}
