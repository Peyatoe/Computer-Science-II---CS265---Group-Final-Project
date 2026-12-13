package application;
import java.util.*;
import java.io.FileWriter;
import java.io.IOException;

public class QueueClass<T extends Item> {
    private final RestockStack<T> restockStack = new RestockStack<>();

    String outputFile = "stockList.txt";
    FileWriter writer = null;

    private final Queue<T> items = new LinkedList<>();

    public boolean enqueue(T item) {
        return items.offer(item);
    }

    public T dequeue() {
        return items.poll();
    }

    public T peek() {
        return items.peek();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public Item callRestock() {
        T item = restockStack.restockRequest();
        enqueue(item);
        return item;
    }

    public void printQueue(Queue<?> queue) {
        for (Object item : queue) {
            System.out.println(item);
        }
    }

    public String processQueue() {
        //calls getStock to check if stock value is anything other than 0
        if (Objects.equals(items.peek().getStock(), Integer.valueOf(0))) {
            T item = dequeue();
            restockStack.push(item);
            return "Sent to restock stack and dequeued " + item;
        } else {
            try (FileWriter writer = new FileWriter("stockList.txt", true)) {
                T item = dequeue();
                writer.write(item.toString());
                return "Proccessed and wrote to stockList.txt " + item;
            } catch (IOException e) {
                e.printStackTrace();
                return "An error occurred.";
            }
        }
    }
}