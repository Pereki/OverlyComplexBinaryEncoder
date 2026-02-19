package org.example;

import org.example.consumer.EventConsumer;
import org.example.model.event.Event;
import org.example.queue.EventQueue;
import org.example.service.DelegateComputingService;
import org.example.service.EventCreationService;


public class Main {

    public static EventConsumer eventConsumer = new EventConsumer();
    public static EventQueue eventQueue = new EventQueue();
    public static DelegateComputingService delegateComputingService = new DelegateComputingService(eventQueue, eventConsumer);

    public static void main(String[] args) {
        if(args.length == 0) {
            System.out.println("No arguments provided.");
            return;
        }

        Event event = EventCreationService.createEncodeEvent(args[0]);
        delegateComputingService.compute(event);
    }
}