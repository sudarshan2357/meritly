package com.meritly.repository;

import com.meritly.entity.Recruiter;
import com.meritly.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RecruiterRepository extends JpaRepository<Recruiter, Long> {

    Optional<Recruiter> findByUser(User user);

    Optional<Recruiter> findByUserId(Long userId);

}