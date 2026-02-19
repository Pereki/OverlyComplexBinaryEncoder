package org.example.consumer;

public interface Consumer<T>{
        void consume(T event);
}
