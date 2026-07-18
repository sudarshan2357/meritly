package com.meritly.repository;

import com.meritly.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SkillRepository extends JpaRepository<Skill, Long> {

    Optional<Skill> findByCanonicalName(String canonicalName);

    boolean existsByCanonicalName(String canonicalName);

}