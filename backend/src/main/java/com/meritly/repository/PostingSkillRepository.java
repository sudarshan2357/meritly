package com.meritly.repository;

import com.meritly.entity.Posting;
import com.meritly.entity.PostingSkill;
import com.meritly.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PostingSkillRepository extends JpaRepository<PostingSkill, Long> {

    List<PostingSkill> findByPosting(Posting posting);

    List<PostingSkill> findBySkill(Skill skill);

    Optional<PostingSkill> findByPostingAndSkill(
            Posting posting,
            Skill skill
    );

    boolean existsByPostingAndSkill(
            Posting posting,
            Skill skill
    );

}