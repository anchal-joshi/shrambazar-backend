
package com.shrambazar.service.profile;

import com.shrambazar.dto.profile.*;
import com.shrambazar.entity.*;
import com.shrambazar.service.CurrentUserService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProfileService {

    private final CurrentUserService currentUserService;

    public ProfileService(CurrentUserService currentUserService) {
        this.currentUserService = currentUserService;
    }

    @Transactional(readOnly = true)
    public SeekerProfileResponse getSeekerProfile() {

        SeekerProfile profile =
                currentUserService.getCurrentSeekerProfile();

        User user = profile.getUser();

        return new SeekerProfileResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getDateOfBirth(),
                profile.getProfilePictureUrl(),
                profile.getBio(),
                profile.getAddress(),
                profile.getPreferredTravelDistanceKm()
        );
    }

    @Transactional
    public SeekerProfileResponse updateSeekerProfile(
            SeekerProfileUpdateRequest request) {

        SeekerProfile profile =
                currentUserService.getCurrentSeekerProfile();

        User user = profile.getUser();

        user.setFullName(request.fullName().trim());
        user.setPhoneNumber(request.phoneNumber());
        user.setDateOfBirth(request.dateOfBirth());

        profile.setAddress(request.address());
        profile.setProfilePictureUrl(request.profilePictureUrl());
        profile.setBio(request.bio());
        profile.setPreferredTravelDistanceKm(
                request.preferredTravelDistanceKm()
        );

        return getSeekerProfile();
    }

    @Transactional(readOnly = true)
    public ProviderProfileResponse getProviderProfile() {

        ProviderProfile profile =
                currentUserService.getCurrentProviderProfile();

        User user = profile.getUser();

        return new ProviderProfileResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getDateOfBirth(),
                profile.getProfilePictureUrl(),
                profile.getAddress(),
                profile.getBusinessName(),
                profile.getBusinessLocation(),
                profile.getBusinessDescription()
        );
    }

    @Transactional
    public ProviderProfileResponse updateProviderProfile(
            ProviderProfileUpdateRequest request) {

        ProviderProfile profile =
                currentUserService.getCurrentProviderProfile();

        User user = profile.getUser();

        user.setFullName(request.fullName().trim());
        user.setPhoneNumber(request.phoneNumber());
        user.setDateOfBirth(request.dateOfBirth());

        profile.setAddress(request.address());
        profile.setProfilePictureUrl(request.profilePictureUrl());
        profile.setBusinessName(request.businessName());
        profile.setBusinessLocation(request.businessLocation());
        profile.setBusinessDescription(request.businessDescription());

        return getProviderProfile();
    }
}
