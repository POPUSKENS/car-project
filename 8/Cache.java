import java.util.LinkedList;

public class Cache<T> {
    private final LinkedList<T> items;
    private final int maxSize;

    public Cache(int maxSize) {
        if (maxSize <= 0) {
            throw new IllegalArgumentException("Max size must be positive");
        }
        this.maxSize = maxSize;
        this.items = new LinkedList<>();
    }

    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        
        // Удаляем самый старый элемент, если достигли максимального размера
        if (items.size() >= maxSize) {
            items.removeFirst();
        }
        
        items.addLast(item);
    }
    
    public boolean remove(T item) {
        return items.remove(item);
    }

    public boolean exists(T item) {
        return items.contains(item);
    }

    public T getFirst() {
        return items.isEmpty() ? null : items.getFirst();
    }

    public T getLast() {
        return items.isEmpty() ? null : items.getLast();
    }

    public T getItemByIndex(int i) {
        if (i < 0 || i >= items.size()) {
            return null;
        }
        return items.get(i);
    }

     public int size() {
        return items.size();
    }


    public int getMaxSize() {
        return maxSize;
    }

    @Override
    public String toString() {
        return "Cache{size=" + items.size() + ", maxSize=" + maxSize + ", items=" + items + "}";
    }
}
