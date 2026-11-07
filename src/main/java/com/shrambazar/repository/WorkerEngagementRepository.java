
package com.shrambazar.repository;

import com.shrambazar.entity.WorkerEngagement;
import com.shrambazar.enums.EngagementStatus;

import jakarta.persistence.LockModeType;
import jakarta.persistence.QueryHint;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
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

    @Query("""
        SELECT COUNT(e)
        FROM WorkerEngagement e
        WHERE e.application.jobPost.id = :jobId
        AND e.status IN :statuses
        """)
    long countByJobAndStatuses(
            @Param("jobId") Long jobId,
            @Param("statuses") Collection<EngagementStatus> statuses
    );

    @Query("""
        SELECT e
        FROM WorkerEngagement e
        WHERE e.id = :engagementId
        AND e.application.seekerProfile.id = :seekerProfileId
        """)
    Optional<WorkerEngagement> findForSeeker(
            @Param("engagementId") Long engagementId,
            @Param("seekerProfileId") Long seekerProfileId
    );
}
