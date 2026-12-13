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

    public boolean callRestock() {
        T item = restockStack.restockRequest();
        if (item == null) {
            return false;
        } else {
            enqueue(item);
            return true;
        }
    }

    public String processQueue() {
        //calls getStock to check if stock value is anything other than 0
        if (Objects.equals(items.peek().getStock(), Integer.valueOf(0))) {
            T item = dequeue();
            restockStack.push(item);
            return "Dequeued and not proccessed?";
        } else {
            try (FileWriter writer = new FileWriter("stockList.txt", true)) {
                T item = dequeue();
                writer.write(item.toString());
                return "Proccessed!";
            } catch (IOException e) {
                e.printStackTrace();
                return "An error occurred.";
            }
        }
    }
}