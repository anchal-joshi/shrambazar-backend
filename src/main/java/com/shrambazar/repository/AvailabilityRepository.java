
package com.shrambazar.repository;

import com.shrambazar.entity.Availability;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AvailabilityRepository
        extends JpaRepository<Availability, Long> {

    List<Availability> findBySeekerProfileId(Long seekerProfileId);

    List<Availability> findBySeekerProfileIdAndActiveTrueOrderByStartDateAscStartTimeAsc(
            Long seekerProfileId
    );

    boolean existsByIdAndSeekerProfileId(Long id, Long seekerProfileId);
}
