package com.illoy.userservice.repository;

import com.illoy.userservice.db.entity.User;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@SuppressWarnings("NullableProblems")
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT EXISTS(SELECT 1 FROM User u WHERE u.email = :email or u.phone = :phone)")
    boolean existsByEmailOrPhoneForUpdate(@Param("email") String email,
                               @Param("phone") String phone);
}
