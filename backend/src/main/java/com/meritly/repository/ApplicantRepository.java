package com.meritly.repository;

import com.meritly.entity.Applicant;
import com.meritly.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ApplicantRepository extends JpaRepository<Applicant, Long> {

    Optional<Applicant> findByUser(User user);

    Optional<Applicant> findByUserId(Long userId);
}