package com.shrambazar.repository;

import com.shrambazar.entity.SeekerSkill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeekerSkillRepository
        extends JpaRepository<SeekerSkill, Long> {

    List<SeekerSkill> findBySeekerProfileId(Long seekerProfileId);
}