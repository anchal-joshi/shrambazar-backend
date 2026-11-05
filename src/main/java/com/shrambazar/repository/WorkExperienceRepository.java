package com.shrambazar.repository;

import com.shrambazar.entity.WorkExperience;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkExperienceRepository
        extends JpaRepository<WorkExperience, Long> {

    List<WorkExperience> findBySeekerProfileId(Long seekerProfileId);
}