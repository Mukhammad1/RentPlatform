package org.jotaro.rentplatform.rentplatform.controller;

import org.jotaro.rentplatform.rentplatform.entity.RentalRequest;
import org.jotaro.rentplatform.rentplatform.repository.RentalRequestRepository;
import org.jotaro.rentplatform.rentplatform.service.RentalRequestService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rental-requests")
public class RentalRequestController {
    private final RentalRequestService rentalRequestService;

    RentalRequestController(RentalRequestService rentalRequestService) {
        this.rentalRequestService = rentalRequestService;
    }

    @PostMapping
    public RentalRequest createRequest(@RequestParam Long tenantId, @RequestParam Long propertyId) {
        return rentalRequestService.createRequest(tenantId, propertyId);
    }

    @PatchMapping("/{id}/status")
    public void changeStatus(@PathVariable(name = "id") Long requestId, @RequestParam RentalRequest.RequestStatus status) {
        rentalRequestService.changeStatus(requestId, status);
    }

    @GetMapping
    public List<RentalRequest> getAllRequests() {
        return rentalRequestService.getAllRequests();
    }

    @GetMapping("/{id}")
    public RentalRequest getRequests(@PathVariable(name = "id") Long requestId) {
        return rentalRequestService.getRequests(requestId);
    }

    @DeleteMapping("/{id}")
    public void deleteRequest(@PathVariable(name = "id") Long requestId) {
        rentalRequestService.deleteRequest(requestId);
    }

    @PatchMapping("/{id}/accept")
    public void acceptRequest(@PathVariable(name = "id") Long requestId, @AuthenticationPrincipal UserDetails userDetails) {
        rentalRequestService.acceptRequest(requestId, userDetails.getUsername());


    }
}

