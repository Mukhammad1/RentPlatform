package org.jotaro.rentplatform.rentplatform.service;

import org.jotaro.rentplatform.rentplatform.repository.RentalContractRepository;
import org.jotaro.rentplatform.rentplatform.repository.RentalRequestRepository;
import org.springframework.stereotype.Service;

@Service
public class RentalContractService {
    private final RentalContractRepository rentalContractRepository;
    private final RentalRequestRepository rentalRequestRepository;

   public RentalContractService(RentalContractRepository rentalContractRepository, RentalRequestRepository rentalRequestRepository) {
        this.rentalContractRepository = rentalContractRepository;
        this.rentalRequestRepository = rentalRequestRepository;
    }



}
