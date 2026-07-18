package com.meritly.repository;

import com.meritly.entity.Applicant;
import com.meritly.entity.ApplicantSkill;
import com.meritly.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ApplicantSkillRepository extends JpaRepository<ApplicantSkill, Long> {

    List<ApplicantSkill> findByApplicant(Applicant applicant);

    List<ApplicantSkill> findBySkill(Skill skill);

    Optional<ApplicantSkill> findByApplicantAndSkill(
            Applicant applicant,
            Skill skill
    );

    boolean existsByApplicantAndSkill(
            Applicant applicant,
            Skill skill
    );

}