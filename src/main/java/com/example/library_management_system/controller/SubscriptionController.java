package com.example.library_management_system.controller;

import com.example.library_management_system.Exception.SubscriptionException;
import com.example.library_management_system.payload.dto.SubscriptionDTO;
import com.example.library_management_system.payload.response.ApiResponse;
import com.example.library_management_system.service.SubscriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @PostMapping("/subscribe")
    public ResponseEntity<SubscriptionDTO> subscribe(
            @Valid @RequestBody SubscriptionDTO subscriptionDTO
    ) throws Exception {
        SubscriptionDTO subscription = subscriptionService.subscribe(subscriptionDTO);
        return ResponseEntity.ok(subscription);
    }

    @GetMapping("/admin/all")
    public ResponseEntity<List<SubscriptionDTO>> getAllSubscriptions() {
        int page = 0;
        int size = 10;
        Pageable pageable = (Pageable) PageRequest.of(page, size);

        List<SubscriptionDTO> subscriptions =
                subscriptionService.getAllSubscriptions(pageable);

        return ResponseEntity.ok(subscriptions);
    }

    @GetMapping("/admin/deactivate-expired")
    public ResponseEntity<ApiResponse> getExpiredSubscriptions() throws SubscriptionException {
        subscriptionService.deacitivateExpiredSubscriptions();
        return ResponseEntity.ok(
                new ApiResponse(
                        "Expired subscriptions deactivated successfully.", true));
    }

    @GetMapping("/admin/all-active")
    public ResponseEntity<SubscriptionDTO> getUsersActiveSubscriptions()
            throws Exception {
            SubscriptionDTO subscriptions =
                    subscriptionService.getUsersActiveSubscriptions();

            return ResponseEntity.ok(subscriptions);

    }

    @PostMapping("/cancel/{subscriptionId}")
    public ResponseEntity<ApiResponse> cancelSubscription(
            @PathVariable Long subscriptionId,
            @RequestParam(required = false) String reason
    ) throws SubscriptionException {

        subscriptionService.cancelSubscription(subscriptionId, reason);
        return ResponseEntity.ok(
                new ApiResponse("Subscription cancelled successfully.", true));
    }

    @PostMapping("/activate")
    public ResponseEntity<ApiResponse> activateSubscription(
            @RequestParam Long subscriptionId,
            @RequestParam Long paymentId
    ) throws SubscriptionException {

        subscriptionService.activateSubscription(subscriptionId, paymentId);
        return ResponseEntity.ok(
                new ApiResponse("Subscription activated successfully.", true));
    }



}
