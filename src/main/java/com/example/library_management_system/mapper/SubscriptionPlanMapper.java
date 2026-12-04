package com.example.library_management_system.mapper;

import com.example.library_management_system.model.SubscriptionPlan;
import com.example.library_management_system.payload.dto.SubscriptionPlanDTO;
import org.springframework.stereotype.Component;

@Component
public class SubscriptionPlanMapper {

    public SubscriptionPlanDTO toDTO(SubscriptionPlan plan){
        if(plan == null) return null;
        return SubscriptionPlanDTO.builder()
                .id(plan.getId())
                .planCode(plan.getPlanCode())
                .name(plan.getName())
                .description(plan.getDescription())
                .durationInDays(plan.getDurationInDays())
                .price(plan.getPrice())
                .currency(plan.getCurrency())
                .booksAllowed(plan.getBooksAllowed())
                .maxDaysPerBook(plan.getMaxDaysPerBook())
                .displayOrder(plan.getDisplayOrder())
                .isActive(plan.getIsActive())
                .isFeatured(plan.getIsFeatured())
                .badgeText(plan.getBadgeText())
                .adminNotes(plan.getAdminNotes())
                .createdBy(plan.getCreatedBy())
                .updatedBy(plan.getUpdatedBy())
                .build();
    }

    public SubscriptionPlan toEntity(SubscriptionPlanDTO planDTO){
        if(planDTO == null) return null;
        return SubscriptionPlan.builder()
                .name(planDTO.getName())
                .planCode(planDTO.getPlanCode())
                .description(planDTO.getDescription())
                .price(planDTO.getPrice())
                .durationInDays(planDTO.getDurationInDays())
                .booksAllowed(planDTO.getBooksAllowed())
                .maxDaysPerBook(planDTO.getMaxDaysPerBook())
                .displayOrder(planDTO.getDisplayOrder() != null ? planDTO.getDisplayOrder() : 0)
                .isActive(planDTO.getIsActive() != null ? planDTO.getIsActive() : true)
                .isFeatured(planDTO.getIsFeatured() != null ? planDTO.getIsFeatured() : false)
                .badgeText(planDTO.getBadgeText())
                .adminNotes(planDTO.getAdminNotes())
                .createdAt(planDTO.getCreatedAt())
                .updatedAt(planDTO.getUpdatedAt())
                .createdBy(planDTO.getCreatedBy())
                .updatedBy(planDTO.getUpdatedBy())
                .build();
    }

    public void updateEntity(SubscriptionPlanDTO planDTO, SubscriptionPlan plan){
        if(planDTO == null || plan == null) return;

        if(planDTO.getName() != null) plan.setName(planDTO.getName());
        if(planDTO.getPlanCode() != null) plan.setPlanCode(planDTO.getPlanCode());
        if(planDTO.getCurrency() != null) plan.setCurrency(planDTO.getCurrency());
        if(planDTO.getDescription() != null) plan.setDescription(planDTO.getDescription());
        if(planDTO.getPrice() != null) plan.setPrice(planDTO.getPrice());
        if(planDTO.getDurationInDays() != null) plan.setDurationInDays(planDTO.getDurationInDays());
        if(planDTO.getBooksAllowed() != null) plan.setBooksAllowed(planDTO.getBooksAllowed());
        if(planDTO.getMaxDaysPerBook() != null) plan.setMaxDaysPerBook(planDTO.getMaxDaysPerBook());
        if(planDTO.getDisplayOrder()  != null) plan.setDisplayOrder(planDTO.getDisplayOrder());
        if(planDTO.getIsActive() != null) plan.setIsActive(planDTO.getIsActive());
        if(planDTO.getIsFeatured() != null) plan.setIsFeatured(planDTO.getIsFeatured());
        if(planDTO.getBadgeText() != null) plan.setBadgeText(planDTO.getBadgeText());
        if(planDTO.getAdminNotes() != null) plan.setAdminNotes(planDTO.getAdminNotes());
        if(planDTO.getCreatedBy() != null) plan.setCreatedBy(planDTO.getCreatedBy());
        if(planDTO.getUpdatedBy() != null) plan.setUpdatedBy(planDTO.getUpdatedBy());

    }

}
