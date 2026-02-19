package org.example.service;

import org.example.consumer.EventConsumer;
import org.example.model.event.Event;
import org.example.queue.EventQueue;

public class DelegateComputingService {
    EventQueue eventQueue;
    EventConsumer eventConsumer;

    public DelegateComputingService(EventQueue eventQueue, EventConsumer eventConsumer) {
        this.eventQueue = eventQueue;
        this.eventConsumer = eventConsumer;

        this.eventQueue.addConsumer(eventConsumer);
    }


    public void compute(Event event) {
        eventQueue.add(event);
    }
}
