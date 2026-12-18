package project.library_app.Required;

import project.library_app.App.Checkout.CheckoutRecord;
import java.util.PriorityQueue;

public class FollowUpQueue {
    // Prints the loans in insertion order, then polls them out by nearest due date
    public static void print(Iterable<CheckoutRecord> loans) {
        PriorityQueue<CheckoutRecord> queue = new PriorityQueue<>(CheckoutRecord.BY_DUE_DATE);

        System.out.println("Insertion order:");
        for (CheckoutRecord r : loans) {
            System.out.println("  " + r);
            queue.offer(r);
        }

        System.out.println("Items to follow up on:");
        while (!queue.isEmpty()) {
            CheckoutRecord r = queue.poll();
            System.out.println("  " + r.getDueDate() + "  " + r.getItem().getTitle() + " -> " + r.getPatron());
        }
    }
}
