package org.jotaro.rentplatform.rentplatform.repository;

import org.jotaro.rentplatform.rentplatform.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long> {
}
