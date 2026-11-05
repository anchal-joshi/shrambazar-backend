package com.shrambazar.repository;

import com.shrambazar.entity.JobPost;
import com.shrambazar.enums.JobPostStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobPostRepository extends JpaRepository<JobPost, Long> {

    List<JobPost> findByProviderProfileIdOrderByCreatedAtDesc(Long providerId);

    List<JobPost> findByStatusOrderByCreatedAtDesc(JobPostStatus status);

    List<JobPost> findByProviderProfileIdAndStatus(
            Long providerId,
            JobPostStatus status
    );
}