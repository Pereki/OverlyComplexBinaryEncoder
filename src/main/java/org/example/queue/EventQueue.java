package org.example.queue;

import org.example.consumer.Consumer;
import org.example.model.event.Event;

import java.util.ArrayList;
import java.util.List;

public class EventQueue implements AbstractQueue<Event> {

    private final List<Event> internalEventList = new ArrayList<>();
    private org.example.consumer.Consumer<Event> consumer;


    @Override
    public void add(Event item) {
        internalEventList.add(item);
        notifyConsumer(item);
    }

    @Override
    public Event remove() {
        return internalEventList.isEmpty() ? null : internalEventList.removeFirst();
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    private void notifyConsumer(Event event) {
        if(consumer != null){
            consumer.consume(event);
            internalEventList.remove(event);
        }
    }

    @Override
    public void addConsumer(Consumer<Event> consumer) {
        this.consumer = consumer;
    }
}
