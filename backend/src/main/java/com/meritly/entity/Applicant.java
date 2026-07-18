package com.meritly.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "applicants")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Applicant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "user_id",
            nullable = false,
            unique = true
    )
    private User user;

    @Column(name = "full_name", length = 255)
    private String fullName;

    @Column(precision = 3, scale = 2)
    private BigDecimal gpa;

    @Column(name = "work_auth_status", length = 100)
    private String workAuthStatus;

    @Column(name = "resume_path", length = 500)
    private String resumePath;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "applicant",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<ApplicantSkill> applicantSkills = new ArrayList<>();

    @OneToMany(mappedBy = "applicant")
    private List<Application> applications = new ArrayList<>();

    @OneToMany(mappedBy = "applicant")
    private List<MatchScore> matchScores = new ArrayList<>();
}