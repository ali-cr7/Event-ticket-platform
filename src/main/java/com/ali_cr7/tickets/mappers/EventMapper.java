package com.ali_cr7.tickets.mappers;

import com.ali_cr7.tickets.domain.CreateEventRequest;
import com.ali_cr7.tickets.domain.CreateTicketTypeRequest;
import com.ali_cr7.tickets.domain.entities.Event;
import com.ali_cr7.tickets.domain.dto.*;
import com.ali_cr7.tickets.domain.entities.TicketType;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EventMapper {
    CreateTicketTypeRequest fromDto(CreateTicketTypeRequestDto dto);
    CreateEventRequest fromDto(CreateEventRequestDto dto);
    CreateEventResponseDto toDto(Event event);
    ListEventTicketTypeResponseDto toDto(TicketType ticketType);
    ListEventResponseDto toListEventResponseDto(Event event);
}
