package com.meritly.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "skills")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "canonical_name", nullable = false, unique = true, length = 150)
    private String canonicalName;

    @OneToMany(mappedBy = "skill")
    private List<SkillAlias> aliases = new ArrayList<>();

    @OneToMany(mappedBy = "skill")
    private List<ApplicantSkill> applicantSkills = new ArrayList<>();

    @OneToMany(mappedBy = "skill")
    private List<PostingSkill> postingSkills = new ArrayList<>();

}