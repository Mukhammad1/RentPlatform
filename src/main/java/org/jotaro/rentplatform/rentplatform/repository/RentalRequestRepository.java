package org.jotaro.rentplatform.rentplatform.repository;

import org.jotaro.rentplatform.rentplatform.entity.RentalRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RentalRequestRepository extends JpaRepository<RentalRequest, Long> {
    Optional<RentalRequest> findByTenantIdAndPropertyIdAndStatusIn(Long tenantId, Long propertyId, List<RentalRequest.RequestStatus> status);
    List<RentalRequest> findByPropertyIdAndStatusAndIdNot(Long propertyId, RentalRequest.RequestStatus status, Long requestId);


}
