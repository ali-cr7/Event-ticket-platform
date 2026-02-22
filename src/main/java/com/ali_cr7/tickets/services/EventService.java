package com.ali_cr7.tickets.services;

import com.ali_cr7.tickets.domain.entities.Event;
import com.ali_cr7.tickets.domain.CreateEventRequest;

import java.util.UUID;

public interface EventService {
    Event createEvent(UUID organizerId, CreateEventRequest event);

}
