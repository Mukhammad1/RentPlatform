package org.jotaro.rentplatform.rentplatform.repository;

import org.jotaro.rentplatform.rentplatform.entity.RentalContract;
import org.jotaro.rentplatform.rentplatform.entity.RentalRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RentalContractRepository extends JpaRepository<RentalContract, Long> {

}
