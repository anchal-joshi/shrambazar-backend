
package com.shrambazar.repository;

import com.shrambazar.entity.SeekerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SeekerProfileRepository
        extends JpaRepository<SeekerProfile, Long> {

    Optional<SeekerProfile> findByUserId(Long userId);

    boolean existsByUserId(Long userId);
}
