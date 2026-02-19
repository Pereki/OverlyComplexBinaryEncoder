package org.example.consumer;

import org.example.model.event.Event;
import org.example.service.BinaryEncoderService;

public class EventConsumer implements Consumer<Event> {

    private final BinaryEncoderService binaryEncoderService = new BinaryEncoderService();

    @Override
    public void consume(Event event) {
        System.out.println("Computing Event with containg Data: " + event.eventData());
        System.out.println(binaryEncoderService.encode(event.eventData().rootContent()));
    }
}
