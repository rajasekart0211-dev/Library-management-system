package com.example.library_management_system.service.impl;

import com.example.library_management_system.Exception.SubscriptionException;
import com.example.library_management_system.mapper.SubscriptionMapper;
import com.example.library_management_system.model.Subscription;
import com.example.library_management_system.model.SubscriptionPlan;
import com.example.library_management_system.model.User;
import com.example.library_management_system.payload.dto.SubscriptionDTO;
import com.example.library_management_system.payload.dto.UserDTO;
import com.example.library_management_system.repository.SubscriptionPlanRepository;
import com.example.library_management_system.repository.SubscriptionRepository;
import com.example.library_management_system.service.SubscriptionService;
import com.example.library_management_system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final SubscriptionMapper subscriptionMapper;
    private final UserService userService;
    private final SubscriptionPlanRepository subscriptionPlanRepository;

    @Override
    public SubscriptionDTO subscribe(SubscriptionDTO dto) throws Exception {
        UserDTO userDTO = userService.getCurrentUser();
        SubscriptionPlan plan = subscriptionPlanRepository
                .findById(dto.getPlanId())
                .orElseThrow(
                        ()-> new Exception("Plan not found")
                );
        Subscription subscription = subscriptionMapper.toEntity(dto, plan, userDTO);
        subscription.initializeFromPlan();
        subscription.setActive(false);
        Subscription savedSubscription =
                subscriptionRepository.save(subscription);
        //create payment logic here

        return subscriptionMapper.toDTO(savedSubscription);
    }

    @Override
    public SubscriptionDTO getUsersActiveSubscriptions() throws Exception {
        UserDTO currentUser = userService.getCurrentUser();
        Subscription subscription =
                subscriptionRepository.findActiveSubscriptionByUserId(
                                currentUser.getId(), LocalDateTime.now())
                .orElseThrow(
                        () -> new SubscriptionException(
                                "No active subscription found for user with id: " + currentUser.getId()));

        return subscriptionMapper.toDTO(subscription);
    }

    @Override
    public SubscriptionDTO cancelSubscription(Long subscriptionId, String reason) throws SubscriptionException {
        Subscription subscription = subscriptionRepository.findById(subscriptionId)
                .orElseThrow(
                        () -> new SubscriptionException("Subscription not found with id: " + subscriptionId)
                );
        subscription.setActive(false);
        subscription.setCancelledAt(LocalDateTime.now());
        subscription.setCancelReason(reason);
        subscriptionRepository.save(subscription);
        return subscriptionMapper.toDTO(subscription);
    }

    @Override
    public SubscriptionDTO activateSubscription(Long subscriptionId, Long paymentId) throws SubscriptionException {
        Subscription subscription = subscriptionRepository.findById(subscriptionId)
                .orElseThrow(
                        () -> new SubscriptionException("Subscription not found with id: " + subscriptionId)
                );

        //verify paymnent logic here

        subscription.setActive(true);
        subscription = subscriptionRepository.save(subscription);
        return subscriptionMapper.toDTO(subscription);
    }

    @Override
    public List<SubscriptionDTO> getAllSubscriptions(Pageable pageable) {
        List<Subscription> subscriptions =
                subscriptionRepository.findAll();
        return subscriptionMapper.toDTOList(subscriptions);
    }

    @Override
    public void deacitivateExpiredSubscriptions() throws SubscriptionException {
        List<Subscription> subscriptions = subscriptionRepository
                .findExpiredActiveSubscriptions(LocalDateTime.now())
                .orElseThrow(
                        ()-> new SubscriptionException("No expired active subscriptions found")
                );
        for (Subscription subscription : subscriptions) {
            subscription.setActive(false);
            subscriptionRepository.save(subscription);
        }
    }


}
