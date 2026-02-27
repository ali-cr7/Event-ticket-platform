package com.ali_cr7.tickets.services;

import com.ali_cr7.tickets.domain.entities.Event;
import com.ali_cr7.tickets.domain.CreateEventRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface EventService {
    Event createEvent(UUID organizerId, CreateEventRequest event);
    Page<Event> listEventsForOrganizer(UUID organizerId, Pageable pageable);

}
