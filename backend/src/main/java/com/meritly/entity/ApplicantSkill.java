package com.meritly.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(
        name = "applicant_skills",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_applicant_skill",
                        columnNames = {"applicant_id", "skill_id"}
                )
        }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApplicantSkill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "applicant_id",
            nullable = false
    )
    private Applicant applicant;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "skill_id",
            nullable = false
    )
    private Skill skill;

}