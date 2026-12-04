package com.example.library_management_system.controller;

import com.example.library_management_system.payload.dto.SubscriptionPlanDTO;
import com.example.library_management_system.payload.response.ApiResponse;
import com.example.library_management_system.service.SubscriptionPlanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/subscription-plan")
public class SubscriptionPlanController {

    private final SubscriptionPlanService subscriptionPlanService;

    @GetMapping
    public ResponseEntity<List<SubscriptionPlanDTO>> getAllSubscriptionPlans(){
        List<SubscriptionPlanDTO> plans = subscriptionPlanService.getAllSubscriptionPlans();
        return ResponseEntity.ok(plans);
    }

    @PostMapping("/admin/mk")
    public ResponseEntity<SubscriptionPlanDTO> createSubscriptionPlan(
            @Valid @RequestBody SubscriptionPlanDTO dto
    ) throws Exception {
        SubscriptionPlanDTO savedDto = subscriptionPlanService.createSubscriptionPlan(dto);
        return ResponseEntity.ok(savedDto);
    }

    @PutMapping("/admin/{id}")
    public ResponseEntity<SubscriptionPlanDTO> updateSubscriptionPlan(
            @PathVariable Long id,@Valid @RequestBody SubscriptionPlanDTO planDTO) throws Exception {
        SubscriptionPlanDTO dto = subscriptionPlanService.updateSubscriptionPlan(id, planDTO);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/admin/rm/{id}")
    public ResponseEntity<ApiResponse> deleteSubscriptionPlan(@PathVariable Long id){
        subscriptionPlanService.deleteSubscriptionPlan(id);
        return ResponseEntity.ok(new ApiResponse(
                "Subscription Deleted Successfully", true)
        );
    }

}
