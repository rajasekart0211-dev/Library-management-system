package com.example.library_management_system.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn(nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(nullable = false)
    private SubscriptionPlan subscriptionPlan;

    private String planName;

    private String planCode;

    private Long price;

    @Column(nullable = false)
    private Integer maxBooksAllowed;

    @Column(nullable = false)
    private Integer maxDaysPerBook;

    private Boolean active = true;

    @Column(nullable = false)
    private LocalDateTime startDate;

    @Column(nullable = false)
    private LocalDateTime endDate;

    private Boolean autoRenew = false;

    private LocalDateTime cancelledAt;

    private String cancelReason;

    private String note;

    @CreationTimestamp
    @Column(nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    public boolean isValid(){
        if(!active){
            return false;
        }
        LocalDateTime today = LocalDateTime.now();

        return !today.isBefore(startDate) && !today.isAfter(endDate);
    }

    public boolean isExpired(){
        return LocalDateTime.now().isAfter(endDate);
    }

    public long getDaysRemaining(){
        if(isExpired()) return 0;

        return ChronoUnit.DAYS.between(LocalDateTime.now(), endDate);
    }

    public void calculateEndDate(){
        if(subscriptionPlan != null && startDate != null){
            this.endDate = startDate.plusDays(subscriptionPlan.getDurationInDays());
        }
    }

    public void initializeFromPlan(){
        if(subscriptionPlan != null){
            this.planName = subscriptionPlan.getName();
            this.planCode = subscriptionPlan.getPlanCode();
            this.price = subscriptionPlan.getPrice();
            this.maxBooksAllowed = subscriptionPlan.getBooksAllowed();
            this.maxDaysPerBook = subscriptionPlan.getMaxDaysPerBook();
            if(startDate == null){
                this.startDate = LocalDateTime.now();
            }
            calculateEndDate();
        }
    }

}
