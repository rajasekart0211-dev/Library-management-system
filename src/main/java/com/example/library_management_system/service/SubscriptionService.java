package com.example.library_management_system.service;

import com.example.library_management_system.Exception.SubscriptionException;
import com.example.library_management_system.payload.dto.SubscriptionDTO;

import org.springframework.data.domain.Pageable;

import java.util.List;

public interface SubscriptionService {

    SubscriptionDTO subscribe(SubscriptionDTO dto) throws Exception;

    SubscriptionDTO getUsersActiveSubscriptions() throws Exception;

    SubscriptionDTO cancelSubscription(Long subscriptionId, String reason) throws SubscriptionException;

    SubscriptionDTO activateSubscription(Long subscriptionId, Long paymentId) throws SubscriptionException;

    List<SubscriptionDTO> getAllSubscriptions(Pageable pageable);

    void deacitivateExpiredSubscriptions() throws SubscriptionException;

}
