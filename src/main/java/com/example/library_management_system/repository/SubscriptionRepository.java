package com.example.library_management_system.repository;

import com.example.library_management_system.model.Subscription;
import org.springframework.cglib.core.Local;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

    @Query("select s from Subscription s where s.user.id = :userId"+
            " And s.active = true And " +
            "s.startDate<=:today and s.endDate>=:today"
    )
    Optional<Subscription> findActiveSubscriptionByUserId(
            @Param("userId") Long userId,
            @Param("today")LocalDateTime time
            );

    @Query("select s from Subscription s where s.active=true " +
            "And s.endDate<:today")
    Optional<List<Subscription>> findExpiredActiveSubscriptions(
            @Param("today") LocalDateTime today
            );

}
