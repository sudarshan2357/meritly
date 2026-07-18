package com.meritly.repository;

import com.meritly.entity.SkillAlias;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SkillAliasRepository extends JpaRepository<SkillAlias, Long> {

    Optional<SkillAlias> findByAliasName(String aliasName);

    boolean existsByAliasName(String aliasName);

}