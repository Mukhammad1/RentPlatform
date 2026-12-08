package org.jotaro.rentplatform.rentplatform.repository;

import org.jotaro.rentplatform.rentplatform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
