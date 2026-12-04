package com.example.library_management_system.payload.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubscriptionPlanDTO {

    private Long id;

    @Column(nullable = false, unique = true)
    private String planCode;

    @Column(nullable = false,length = 100)
    private String name;

    private String description;

    @Column(nullable = false)
    private Integer durationInDays;

    @Column(nullable = false)
    private Long price;

    private String currency = "INR";

    @Column(nullable = false)
    @Positive(message = "Books allowed must be a positive number")
    private Integer booksAllowed;

    @Column(nullable = false)
    @Positive(message = "Max days per book must be a positive number")
    private Integer maxDaysPerBook;

    private Integer displayOrder=0;

    private Boolean isActive = true;

    private Boolean isFeatured = false;

    private String badgeText;

    private String adminNotes;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private String createdBy;

    private String updatedBy;

}
