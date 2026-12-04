package com.example.library_management_system.service.impl;

import com.example.library_management_system.mapper.SubscriptionPlanMapper;
import com.example.library_management_system.model.SubscriptionPlan;
import com.example.library_management_system.payload.dto.SubscriptionPlanDTO;
import com.example.library_management_system.payload.dto.UserDTO;
import com.example.library_management_system.repository.SubscriptionPlanRepository;
import com.example.library_management_system.service.SubscriptionPlanService;
import com.example.library_management_system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubscriptionPlanServiceImpl implements SubscriptionPlanService {

    private final SubscriptionPlanMapper subscriptionPlanMapper;
    private final SubscriptionPlanRepository subscriptionPlanRepository;
    private final UserService userService;

    @Override
    public SubscriptionPlanDTO createSubscriptionPlan(SubscriptionPlanDTO subscriptionPlanDTO) throws Exception {

        if(subscriptionPlanRepository.existsByPlanCode(subscriptionPlanDTO.getPlanCode())) {
            throw new Exception("Subscription plan with the same plan code already exists");
        }

        SubscriptionPlan subscriptionPlan
                = subscriptionPlanMapper.toEntity(subscriptionPlanDTO);

        UserDTO currentUser = userService.getCurrentUser();
        subscriptionPlan.setCreatedBy(currentUser.getFullName());
        subscriptionPlan.setUpdatedBy(currentUser.getFullName());
        SubscriptionPlan savedPlan = subscriptionPlanRepository.save(subscriptionPlan);

        return subscriptionPlanMapper.toDTO(savedPlan);
    }

    @Override
    public SubscriptionPlanDTO updateSubscriptionPlan(Long id, SubscriptionPlanDTO subscriptionPlanDTO) throws Exception {

        SubscriptionPlan plan = subscriptionPlanRepository.findById(id)
                .orElseThrow(
                    () -> new RuntimeException("Subscription plan not found with id: " + id)
                );

        subscriptionPlanMapper.updateEntity(subscriptionPlanDTO, plan);
        plan.setUpdatedBy(userService.getCurrentUser().getFullName());
        subscriptionPlanRepository.save(plan);
        return subscriptionPlanMapper.toDTO(plan);
    }

    @Override
    public void deleteSubscriptionPlan(Long id){
        SubscriptionPlan plan = subscriptionPlanRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Subscription plan not found with id: " + id)
                );
        subscriptionPlanRepository.deleteById(id);
    }

    @Override
    public List<SubscriptionPlanDTO> getAllSubscriptionPlans() {
        return subscriptionPlanRepository
                .findAll()
                .stream()
                .map(subscriptionPlanMapper::toDTO)
                .toList();
    }
}
