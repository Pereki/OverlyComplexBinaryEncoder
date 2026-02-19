package org.example.queue;

import org.example.consumer.Consumer;

public interface AbstractQueue<T>{
    void add(T item);
    T remove();
    boolean isEmpty();
    void addConsumer(Consumer<T> consumer);
}
