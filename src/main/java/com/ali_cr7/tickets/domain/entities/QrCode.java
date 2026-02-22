package com.ali_cr7.tickets.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Table(name = "qr_code")
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Getter
@Setter
public class QrCode {
    @Id
    @Column(name = "id",nullable = false,updatable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "qr_code_status")
    @Enumerated(EnumType.STRING)
    private QrCodeStatusEnum qrCodeStatus;
    @Column(name = "value",nullable = false)
    private String value;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_id")
    private Ticket ticket;
    @CreatedDate
    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;
    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof QrCode qrCode)) return false;
        return Objects.equals(getId(), qrCode.getId()) && getQrCodeStatus() == qrCode.getQrCodeStatus() && Objects.equals(getValue(), qrCode.getValue()) && Objects.equals(getCreatedAt(), qrCode.getCreatedAt()) && Objects.equals(getUpdatedAt(), qrCode.getUpdatedAt());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getQrCodeStatus(), getValue(), getCreatedAt(), getUpdatedAt());
    }
}
