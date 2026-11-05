
package com.shrambazar.repository;

import com.shrambazar.entity.WorkerEngagement;
import com.shrambazar.enums.EngagementStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WorkerEngagementRepository
        extends JpaRepository<WorkerEngagement, Long> {

    Optional<WorkerEngagement> findByApplicationId(Long applicationId);

    List<WorkerEngagement> findByApplicationSeekerProfileId(
            Long seekerProfileId
    );

    List<WorkerEngagement> findByApplicationJobPostProviderProfileId(
            Long providerProfileId
    );

    List<WorkerEngagement> findByApplicationJobPostId(Long jobPostId);

    List<WorkerEngagement> findByStatus(EngagementStatus status);

    boolean existsByApplicationId(Long applicationId);
}
