package com.ali_cr7.tickets.controllers;

import com.ali_cr7.tickets.domain.CreateEventRequest;
import com.ali_cr7.tickets.domain.dto.CreateEventRequestDto;
import com.ali_cr7.tickets.domain.dto.CreateEventResponseDto;
import com.ali_cr7.tickets.domain.entities.Event;
import com.ali_cr7.tickets.mappers.EventMapper;
import com.ali_cr7.tickets.services.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping(params = "api/v1/events")
@RequiredArgsConstructor
public class EventController {
    final EventMapper eventMapper;
    final EventService  eventService;
    public ResponseEntity <CreateEventResponseDto> createEvent (
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody CreateEventRequestDto createEventRequestDto
            )
    {
        CreateEventRequest createEventRequest = eventMapper.fromDto(createEventRequestDto);
        UUID userId =  UUID.fromString(jwt.getSubject());
        Event createdEvent = eventService.createEvent(userId , createEventRequest);
        CreateEventResponseDto createEventResponseDto = eventMapper.toDto(createdEvent);
        return new ResponseEntity<>(createEventResponseDto , HttpStatus.CREATED);


    }
}
