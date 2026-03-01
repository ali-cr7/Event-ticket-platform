package com.ali_cr7.tickets.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name="events")
@Getter
@Setter
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor
@Builder
public class Event {
    @Id
    @Column(name = "id",nullable = false,updatable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "name",nullable = false)
    private String name;
    @Column(name= " start_time")
    private LocalDateTime startTime;
    @Column(name = "end_time")
    private LocalDateTime endTime;
    @Column(name = "venue",nullable = false)
    private String venue;
    @Column(name = "sales_start_time")
    private LocalDateTime salesStartDate;
    @Column(name = "sales_end_date")
    private  LocalDateTime salesEndDate;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="organizer_id")
    private User organizer;
    @ManyToMany(mappedBy = "attendingEvents")
    private List<User> attendees = new ArrayList<>();
    @ManyToMany(mappedBy = "staffingEvents")
    private List<User> staff = new ArrayList<>();

    @Column(name = "status" ,nullable = false)
    @Enumerated(EnumType.STRING)
    private EventStatusEnum status;
    @CreatedDate
    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;
    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TicketType> ticketTypes = new ArrayList<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Event event)) return false;
        return Objects.equals(getId(), event.getId()) && Objects.equals(getName(), event.getName()) && Objects.equals(getStartTime(), event.getStartTime()) && Objects.equals(getEndTime(), event.getEndTime()) && Objects.equals(getVenue(), event.getVenue()) && Objects.equals(getSalesStartDate(), event.getSalesStartDate()) && Objects.equals(getSalesEndDate(), event.getSalesEndDate()) && getStatus() == event.getStatus() && Objects.equals(getCreatedAt(), event.getCreatedAt()) && Objects.equals(getUpdatedAt(), event.getUpdatedAt());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getName(), getStartTime(), getEndTime(), getVenue(), getSalesStartDate(), getSalesEndDate(), getStatus(), getCreatedAt(), getUpdatedAt());
    }
}
