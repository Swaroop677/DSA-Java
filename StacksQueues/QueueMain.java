package StacksQueues;

import java.util.Queue;

public class QueueMain {
    public static void main(String[] args) throws Exception{
        DynamicQueue queue = new DynamicQueue(5);
        queue.insert(3);
        queue.insert(6);
        queue.insert(5);
        queue.insert(19);
        queue.insert(1);

        queue.display();
        System.out.println("Item removed:" + queue.remove());
        queue.insert(133);
        queue.display();
    }
}