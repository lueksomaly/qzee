package com.api.qzee.dto.response;

import java.time.Instant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QueueResponse {
    @NotNull(message = "ID cannot be null")
    @Positive(message = "ID must be a positive number")
    private Long id;

    @NotBlank(message = "Ticket number cannot be blank")
    @Size(min = 1, max = 50, message = "Ticket number must be between 1 and 50 characters")
    private String ticketNumber;

    @NotBlank(message = "Customer name cannot be blank")
    @Size(min = 1, max = 100, message = "Customer name must be between 1 and 100 characters")
    private String customerName;

    @NotBlank(message = "Service type cannot be blank")
    @Size(min = 1, max = 50, message = "Service type must be between 1 and 50 characters")
    private String serviceType;

    @NotBlank(message = "Status cannot be blank")
    private String status;

    @NotNull(message = "Created date cannot be null")
    private Instant createdAt;
}

