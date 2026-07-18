package com.meritly.repository;

import com.meritly.entity.Applicant;
import com.meritly.entity.MatchScore;
import com.meritly.entity.Posting;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MatchScoreRepository extends JpaRepository<MatchScore, Long> {

    List<MatchScore> findByApplicant(Applicant applicant);

    List<MatchScore> findByPostingOrderByOverallScoreDesc(Posting posting);

    Optional<MatchScore> findByApplicantAndPosting(
            Applicant applicant,
            Posting posting
    );

    boolean existsByApplicantAndPosting(
            Applicant applicant,
            Posting posting
    );

}