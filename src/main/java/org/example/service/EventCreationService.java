package org.example.service;

import org.example.model.event.Event;
import org.example.model.event.EventData;
import org.example.model.event.EventType;

public class EventCreationService {

    private EventCreationService() {
    }

    public static Event createEncodeEvent(String rootContent) {
        EventData eventData = new EventData(rootContent, new java.util.Date());
        return new Event(EventType.ENCODE_EVENT, eventData);
    }
}
