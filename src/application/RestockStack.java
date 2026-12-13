package application;
import java.util.Stack;

public class RestockStack<T extends Restockable> {
  private final Stack<T> items = new Stack<>();

  public void push(T item) {
    items.push(item);
  }

  public T pop() {
    return items.pop();
  }

  public T peek() {
    return items.peek();
  }

  public boolean isEmpty() {
    return items.isEmpty();
  }

  public int size() {
    return items.size();
  }

  public T restockRequest() {
    if (!items.isEmpty()) {
      items.peek().restock();
      return items.pop();
    } else {
      return null;
    }
  }
}
