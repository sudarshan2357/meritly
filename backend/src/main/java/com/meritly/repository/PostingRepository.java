package com.meritly.repository;

import com.meritly.entity.Posting;
import com.meritly.entity.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostingRepository extends JpaRepository<Posting, Long> {

    List<Posting> findByRecruiter(Recruiter recruiter);

}