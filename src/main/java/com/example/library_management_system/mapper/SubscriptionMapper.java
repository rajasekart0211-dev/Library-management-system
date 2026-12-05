package com.example.library_management_system.mapper;

import com.example.library_management_system.Exception.SubscriptionException;
import com.example.library_management_system.model.Subscription;
import com.example.library_management_system.model.SubscriptionPlan;
import com.example.library_management_system.model.User;
import com.example.library_management_system.payload.dto.SubscriptionDTO;
import com.example.library_management_system.payload.dto.UserDTO;
import com.example.library_management_system.repository.SubscriptionPlanRepository;
import com.example.library_management_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class SubscriptionMapper {

    private final SubscriptionPlanRepository subscriptionPlanRepository;
    private final UserRepository userRepository;

    public SubscriptionDTO toDTO(Subscription subscription){
        if(subscription == null) return null;

        SubscriptionDTO dto = new SubscriptionDTO();
        dto.setId(subscription.getId());

        if(subscription.getUser() != null){
            dto.setUserId(subscription.getUser().getId());
            dto.setUserEmail(subscription.getUser().getFullName());
            dto.setUserEmail(subscription.getUser().getEmail());
        }

        if(subscription.getSubscriptionPlan() != null){
            dto.setPlanId(subscription.getSubscriptionPlan().getId());
        }
        dto.setPlanName(subscription.getPlanName());
        dto.setPlanCode(subscription.getPlanCode());
        dto.setPrice(subscription.getPrice());
        dto.setStartDate(subscription.getStartDate());
        dto.setEndDate(subscription.getEndDate());
        dto.setIsActive(subscription.getActive());
        dto.setMaxBooksAllowed(subscription.getMaxBooksAllowed());
        dto.setMaxDaysPerBook(subscription.getMaxDaysPerBook());
        dto.setAutoRenew(subscription.getAutoRenew());
        dto.setCancelledAt(subscription.getCancelledAt());
        dto.setCancellationReason(subscription.getCancelReason());
        dto.setNote(subscription.getNote());
        dto.setCreatedAt(subscription.getCreatedAt());
        dto.setUpdatedAt(subscription.getUpdatedAt());

        dto.setDaysRemaining(subscription.getDaysRemaining());
        dto.setIsValid(subscription.isValid());
        dto.setIsExpired(subscription.isExpired());

        return dto;

    }

    public Subscription toEntity(SubscriptionDTO dto, SubscriptionPlan plan, UserDTO user)
            throws SubscriptionException {
        if(dto == null) return null;

        Subscription subscription = new Subscription();
        if(dto.getId() != null) {
            subscription.setId(dto.getId());
        }
        subscription.setSubscriptionPlan(plan);
        User user1 = userRepository.findById(user.getId())
                .orElseThrow(() -> new SubscriptionException("User not found with id: " + user.getId()));
        subscription.setUser(user1);
        subscription.initializeFromPlan();

        return subscription;
    }

    public List<SubscriptionDTO> toDTOList(List<Subscription> subscriptionList){
        if(subscriptionList == null) return null;

        return subscriptionList
                .stream()
                .map(this::toDTO)
                .toList();
    }

}
