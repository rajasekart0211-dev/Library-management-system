package com.example.library_management_system.service;

import com.example.library_management_system.payload.dto.SubscriptionPlanDTO;

import java.util.List;

public interface SubscriptionPlanService {

    SubscriptionPlanDTO createSubscriptionPlan(SubscriptionPlanDTO subscriptionPlanDTO) throws Exception;

    SubscriptionPlanDTO updateSubscriptionPlan(Long id, SubscriptionPlanDTO subscriptionPlanDTO) throws Exception;

    void deleteSubscriptionPlan(Long  id);

    List<SubscriptionPlanDTO> getAllSubscriptionPlans();
}
