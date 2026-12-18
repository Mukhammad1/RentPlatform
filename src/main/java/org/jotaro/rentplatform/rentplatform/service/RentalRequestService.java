package org.jotaro.rentplatform.rentplatform.service;

import org.jotaro.rentplatform.rentplatform.entity.Property;
import org.jotaro.rentplatform.rentplatform.entity.RentalRequest;
import org.jotaro.rentplatform.rentplatform.entity.User;
import org.jotaro.rentplatform.rentplatform.repository.PropertyRepository;
import org.jotaro.rentplatform.rentplatform.repository.RentalRequestRepository;
import org.jotaro.rentplatform.rentplatform.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class RentalRequestService {
    private final RentalRequestRepository rentalRequestRepository;
    private final UserRepository userRepository;
    private final PropertyRepository propertyRepository;

    public RentalRequestService(RentalRequestRepository rentalRequestRepository, UserRepository userRepository, PropertyRepository propertyRepository) {
        this.rentalRequestRepository = rentalRequestRepository;
        this.userRepository = userRepository;
        this.propertyRepository = propertyRepository;
    }


    public RentalRequest createRequest(Long tenantId, Long propertyId) {
        List<RentalRequest.RequestStatus> activeStatuses = List.of(
                RentalRequest.RequestStatus.PENDING,
                RentalRequest.RequestStatus.ACCEPTED
        );

        Optional<RentalRequest> request = rentalRequestRepository.findByTenantIdAndPropertyIdAndStatusIn(tenantId, propertyId, activeStatuses);

        if (request.isPresent()) {
            RentalRequest existingRequest = request.get();
            if (existingRequest.getStatus() == RentalRequest.RequestStatus.PENDING) {
                throw new RuntimeException("Вы уже отправили заявку на данное помещение. Заявка на рассмотрении.");
            } else if (existingRequest.getStatus() == RentalRequest.RequestStatus.ACCEPTED) {
                throw new RuntimeException("Вы не можете отправить заявку на данное помещение, так как заявка уже принята.");

            }
        }

        User user = userRepository.findById(tenantId).orElseThrow();
        Property property = propertyRepository.findById(propertyId).orElseThrow();

        if (property.getOwner().getId().equals(tenantId)) {
            throw new RuntimeException("Нельзя арендовать собственное помещение");
        }

        RentalRequest newRequest = new RentalRequest();
        newRequest.setTenant(user);
        newRequest.setProperty(property);
        newRequest.setStatus(RentalRequest.RequestStatus.PENDING);

        return rentalRequestRepository.save(newRequest);
    }

    public List<RentalRequest> getAllRequests() {
        return rentalRequestRepository.findAll();
    }

    public RentalRequest getRequests(Long requestId) {
        return rentalRequestRepository.findById(requestId).orElseThrow();
    }

    public void changeStatus(Long requestId, RentalRequest.RequestStatus status) {
        RentalRequest request = rentalRequestRepository.findById(requestId).orElseThrow();
        request.setStatus(status);
        rentalRequestRepository.save(request);
    }

    public void deleteRequest(Long requestId) {
        rentalRequestRepository.deleteById(requestId);
    }

    @Transactional
    public void acceptRequest(Long requestId, String email) {
        RentalRequest existingRequest = rentalRequestRepository.findById(requestId).orElseThrow(() -> new RuntimeException("Заявка не найдена"));

        Property property = existingRequest.getProperty();

        if (!property.getOwner().getEmail().equals(email)) {
            throw new RuntimeException("Только владелец собственности может принимать заявку");
        }
        if (existingRequest.getStatus() != RentalRequest.RequestStatus.PENDING) {
            throw new RuntimeException("Можно принимать только ту заявку, которая находится на рассмотрении");
        }


        existingRequest.setStatus(RentalRequest.RequestStatus.ACCEPTED);

        List<RentalRequest> excessRequests = rentalRequestRepository.findByPropertyIdAndStatusAndIdNot(property.getId(), RentalRequest.RequestStatus.PENDING, requestId);
        for (RentalRequest o : excessRequests) {
            o.setStatus(RentalRequest.RequestStatus.REJECTED);
        }

        rentalRequestRepository.saveAll(excessRequests);
        rentalRequestRepository.save(existingRequest);


    }
}


