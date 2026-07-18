package com.meritly.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(
        name = "match_scores",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_match_score",
                        columnNames = {"applicant_id", "posting_id"}
                )
        }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatchScore {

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
            name = "posting_id",
            nullable = false
    )
    private Posting posting;

    @Column(
            name = "deterministic_score",
            nullable = false,
            precision = 5,
            scale = 2
    )
    private BigDecimal deterministicScore;

    @Column(
            name = "semantic_score",
            nullable = false,
            precision = 5,
            scale = 2
    )
    private BigDecimal semanticScore;

    @Column(
            name = "overall_score",
            nullable = false,
            precision = 5,
            scale = 2
    )
    private BigDecimal overallScore;

    @Column(
            name = "score_breakdown",
            columnDefinition = "TEXT"
    )
    private String scoreBreakdown;

}