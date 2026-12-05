package com.example.library_management_system.payload.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubscriptionDTO {

    private Long id;

    @NotNull(message = "User is must")
    private Long userId;

    private String userName;

    private String userEmail;

    @NotNull(message = "Subscription Plan id is must")
    private Long planId;

    private String planName;

    private String planCode;

    private Long price;

    private String currency;

    private LocalDateTime startDate;

    private LocalDateTime endDate;

    private Boolean isActive;

    private Integer maxBooksAllowed;

    private Integer maxDaysPerBook;

    private Boolean autoRenew;

    private LocalDateTime cancelledAt;

    private String cancellationReason;

    private String note;

    private Long daysRemaining;

    private Boolean isValid;

    private Boolean isExpired;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
