package com.meritly.repository;

import com.meritly.entity.Applicant;
import com.meritly.entity.Application;
import com.meritly.entity.Posting;
import com.meritly.enums.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByApplicant(Applicant applicant);

    List<Application> findByPosting(Posting posting);

    List<Application> findByStatus(ApplicationStatus status);

    Optional<Application> findByApplicantAndPosting(
            Applicant applicant,
            Posting posting
    );

    boolean existsByApplicantAndPosting(
            Applicant applicant,
            Posting posting
    );

}