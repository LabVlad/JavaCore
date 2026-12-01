package org.example;

import java.util.ArrayDeque;

public class BlockingQueue<E>{

    private final int capacity;

    private final ArrayDeque<E> items;


    public BlockingQueue(int capacity) {
        if(capacity <= 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        this.capacity = capacity;
        this.items = new ArrayDeque<>(capacity);
    }


    public void enqueue(E newItem) throws InterruptedException {
        synchronized (items) {
            while (items.size() == capacity) {
                items.wait();
            }
            items.add(newItem);
            items.notifyAll();
        }
    }


    public E dequeue() throws InterruptedException {
        synchronized (items) {
            while (items.isEmpty()) {
                items.wait();
            }
            var item = items.poll();
            items.notifyAll();
            return item;
        }
    }

    public int size() {
        synchronized(items) {
            return items.size();
        }
    }

}
