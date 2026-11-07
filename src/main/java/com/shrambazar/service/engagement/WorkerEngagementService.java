
package com.shrambazar.service.engagement;

import com.shrambazar.dto.engagement.WorkerEngagementResponse;
import com.shrambazar.entity.*;
import com.shrambazar.enums.*;
import com.shrambazar.repository.*;
import com.shrambazar.service.CurrentUserService;

import com.shrambazar.service.notification.NotificationService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.EnumSet;
import java.util.List;

import com.shrambazar.dto.engagement.ProviderContactResponse;

@Service
public class WorkerEngagementService {

    private final WorkerEngagementRepository engagementRepository;
    private final ApplicationRepository applicationRepository;
    private final JobPostRepository jobPostRepository;
    private final CurrentUserService currentUserService;
    private final NotificationService notificationService;

    public WorkerEngagementService(
            WorkerEngagementRepository engagementRepository,
            ApplicationRepository applicationRepository,
            JobPostRepository jobPostRepository,
            CurrentUserService currentUserService,
            NotificationService notificationService) {

        this.engagementRepository = engagementRepository;
        this.applicationRepository = applicationRepository;
        this.jobPostRepository = jobPostRepository;
        this.currentUserService = currentUserService;
        this.notificationService = notificationService;
    }

    // Provider selects an applicant
    @Transactional
    public WorkerEngagementResponse selectApplicant(
            Long jobId,
            Long applicationId) {

        ProviderProfile provider =
                currentUserService.getCurrentProviderProfile();

        // Lock the job row to prevent concurrent over-selection.
        JobPost job = jobPostRepository
                .findByIdAndProviderProfileIdForUpdate(
                        jobId, provider.getId()
                )
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Job not found"
                        )
                );

        if (job.getStatus() != JobPostStatus.OPEN) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This job is not open"
            );
        }

        Application application =
                applicationRepository.findByIdAndJobPostId(
                        applicationId, jobId
                ).orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Application not found"
                        )
                );

        if (application.getStatus() != ApplicationStatus.PENDING) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This application is no longer pending"
            );
        }

        if (engagementRepository.existsByApplicationId(applicationId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "An engagement already exists for this application"
            );
        }

        long selectedCount = engagementRepository.countByJobAndStatuses(
                jobId,
                EnumSet.of(
                        EngagementStatus.AWAITING_RESPONSE,
                        EngagementStatus.CONFIRMED,
                        EngagementStatus.IN_PROGRESS,
                        EngagementStatus.COMPLETED
                )
        );

        if (selectedCount >= job.getNumberOfWorkersRequired()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Required number of workers has already been selected"
            );
        }

        application.setStatus(ApplicationStatus.SELECTED);
        applicationRepository.save(application);

        WorkerEngagement engagement = new WorkerEngagement();
        engagement.setApplication(application);
        engagement.setStatus(EngagementStatus.AWAITING_RESPONSE);
        engagement.setSelectedAt(LocalDateTime.now());

        WorkerEngagement saved =
                engagementRepository.save(engagement);

        notificationService.createNotification(
                application.getSeekerProfile().getUser(),
                NotificationType.APPLICATION_SELECTED,
                "You've been selected!",
                "You have been selected for "
                        + job.getTitle()
                        + ". Please confirm or decline.",
                "ENGAGEMENT",
                saved.getId()
        );

        return mapToResponse(saved);

    }

    // Seeker views their engagements
    @Transactional(readOnly = true)
    public List<WorkerEngagementResponse> getMyEngagements() {

        SeekerProfile seeker =
                currentUserService.getCurrentSeekerProfile();

        return engagementRepository
                .findByApplicationSeekerProfileId(seeker.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Provider views engagements for their jobs
    @Transactional(readOnly = true)
    public List<WorkerEngagementResponse> getProviderEngagements() {

        ProviderProfile provider =
                currentUserService.getCurrentProviderProfile();

        return engagementRepository
                .findByApplicationJobPostProviderProfileId(provider.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Selected seeker confirms the job
    @Transactional
    public WorkerEngagementResponse confirmEngagement(Long engagementId) {

        SeekerProfile seeker =
                currentUserService.getCurrentSeekerProfile();

        WorkerEngagement engagement =
                findSeekerEngagement(engagementId, seeker.getId());

        validatePendingResponse(engagement);

        if (engagement.getApplication().getJobPost().getStatus()
                == JobPostStatus.CANCELLED) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This job has been cancelled"
            );
        }

        engagement.setStatus(EngagementStatus.CONFIRMED);
        engagement.setRespondedAt(LocalDateTime.now());

        notificationService.createNotification(
                engagement.getApplication()
                        .getJobPost()
                        .getProviderProfile()
                        .getUser(),
                NotificationType.WORKER_CONFIRMED,
                "Worker confirmed the job",
                engagement.getApplication()
                        .getSeekerProfile()
                        .getUser().getFullName()
                        + " confirmed "
                        + engagement.getApplication()
                        .getJobPost().getTitle(),
                "ENGAGEMENT",
                engagement.getId()
        );

        return mapToResponse(engagement);
    }

    // Selected seeker declines the job
    @Transactional
    public WorkerEngagementResponse declineEngagement(Long engagementId) {

        SeekerProfile seeker =
                currentUserService.getCurrentSeekerProfile();

        WorkerEngagement engagement =
                findSeekerEngagement(engagementId, seeker.getId());

        validatePendingResponse(engagement);

        engagement.setStatus(EngagementStatus.DECLINED);
        engagement.setRespondedAt(LocalDateTime.now());

        notificationService.createNotification(
                engagement.getApplication()
                        .getJobPost()
                        .getProviderProfile()
                        .getUser(),
                NotificationType.WORKER_DECLINED,
                "Worker declined the job",
                engagement.getApplication()
                        .getSeekerProfile()
                        .getUser().getFullName()
                        + " declined "
                        + engagement.getApplication()
                        .getJobPost().getTitle(),
                "ENGAGEMENT",
                engagement.getId()
        );

        return mapToResponse(engagement);
    }

    private WorkerEngagement findSeekerEngagement(
            Long engagementId,
            Long seekerProfileId) {

        return engagementRepository.findForSeeker(
                engagementId, seekerProfileId
        ).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Engagement not found"
                )
        );
    }

    private void validatePendingResponse(WorkerEngagement engagement) {

        if (engagement.getStatus() != EngagementStatus.AWAITING_RESPONSE) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This engagement is no longer awaiting a response"
            );
        }
    }

    private WorkerEngagementResponse mapToResponse(
            WorkerEngagement engagement) {

        Application application = engagement.getApplication();
        JobPost job = application.getJobPost();

        return new WorkerEngagementResponse(
                engagement.getId(),
                application.getId(),
                job.getId(),
                job.getTitle(),
                job.getProviderProfile().getUser().getFullName(),
                application.getSeekerProfile().getUser().getFullName(),
                engagement.getStatus(),
                engagement.isProviderCompletionConfirmed(),
                engagement.isSeekerCompletionConfirmed(),
                engagement.getSelectedAt(),
                engagement.getRespondedAt(),
                engagement.getStartedAt(),
                engagement.getCompletedAt()
        );
    }


    // Provider marks confirmed work as started
    @Transactional
    public WorkerEngagementResponse startWork(Long engagementId) {

        ProviderProfile provider =
                currentUserService.getCurrentProviderProfile();

        WorkerEngagement engagement =
                engagementRepository.findForProviderForUpdate(
                        engagementId, provider.getId()
                ).orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Engagement not found"
                        )
                );

        if (engagement.getStatus() != EngagementStatus.CONFIRMED) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Only confirmed engagements can be started"
            );
        }

        if (engagement.getApplication().getJobPost().getStatus()
                == JobPostStatus.CANCELLED) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This job has been cancelled"
            );
        }

        engagement.setStatus(EngagementStatus.IN_PROGRESS);
        engagement.setStartedAt(LocalDateTime.now());

        return mapToResponse(engagement);
    }

    // Provider confirms work completion
    @Transactional
    public WorkerEngagementResponse confirmCompletionByProvider(
            Long engagementId) {

        ProviderProfile provider =
                currentUserService.getCurrentProviderProfile();

        WorkerEngagement engagement =
                engagementRepository.findForProviderForUpdate(
                        engagementId, provider.getId()
                ).orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Engagement not found"
                        )
                );

        return confirmCompletion(engagement, true);
    }

    // Seeker confirms work completion
    @Transactional
    public WorkerEngagementResponse confirmCompletionBySeeker(
            Long engagementId) {

        SeekerProfile seeker =
                currentUserService.getCurrentSeekerProfile();

        WorkerEngagement engagement =
                engagementRepository.findForSeekerForUpdate(
                        engagementId, seeker.getId()
                ).orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Engagement not found"
                        )
                );

        return confirmCompletion(engagement, false);
    }

    // Shared completion logic
    private WorkerEngagementResponse confirmCompletion(
            WorkerEngagement engagement,
            boolean providerConfirmation) {

        if (engagement.getStatus() == EngagementStatus.COMPLETED) {
            return mapToResponse(engagement);
        }

        if (engagement.getStatus() != EngagementStatus.IN_PROGRESS) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Work must be in progress before completion confirmation"
            );
        }

        if (providerConfirmation) {
            engagement.setProviderCompletionConfirmed(true);
        } else {
            engagement.setSeekerCompletionConfirmed(true);
        }

        if (engagement.isProviderCompletionConfirmed() &&
                engagement.isSeekerCompletionConfirmed()) {

            engagement.setStatus(EngagementStatus.COMPLETED);
            engagement.setCompletedAt(LocalDateTime.now());
        }

        return mapToResponse(engagement);
    }


    @Transactional(readOnly = true)
    public ProviderContactResponse getProviderContact(Long engagementId) {

        SeekerProfile seeker =
                currentUserService.getCurrentSeekerProfile();

        WorkerEngagement engagement =
                engagementRepository.findForSeeker(
                        engagementId, seeker.getId()
                ).orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Engagement not found"
                        )
                );

        if (engagement.getStatus() != EngagementStatus.CONFIRMED &&
                engagement.getStatus() != EngagementStatus.IN_PROGRESS &&
                engagement.getStatus() != EngagementStatus.COMPLETED) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Provider contact is available only after confirmation"
            );
        }

        ProviderProfile provider =
                engagement.getApplication()
                        .getJobPost()
                        .getProviderProfile();

        User providerUser = provider.getUser();

        return new ProviderContactResponse(
                providerUser.getFullName(),
                providerUser.getPhoneNumber(),
                provider.getBusinessName(),
                provider.getBusinessLocation()
        );
    }


}
