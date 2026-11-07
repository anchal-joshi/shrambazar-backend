
package com.shrambazar.repository;

import com.shrambazar.entity.VerificationRequest;
import com.shrambazar.enums.VerificationStatus;
import com.shrambazar.enums.VerificationType;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VerificationRequestRepository
        extends JpaRepository<VerificationRequest, Long> {

    List<VerificationRequest> findByUserIdOrderBySubmittedAtDesc(
            Long userId
    );

    Optional<VerificationRequest> findByIdAndUserId(
            Long id,
            Long userId
    );

    List<VerificationRequest> findByStatusOrderBySubmittedAtAsc(
            VerificationStatus status
    );

    boolean existsByUserIdAndTypeAndStatus(
            Long userId,
            VerificationType type,
            VerificationStatus status
    );
}
