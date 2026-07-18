CREATE TABLE IF NOT EXISTS users (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       email VARCHAR(255) NOT NULL UNIQUE,
                       password_hash VARCHAR(255) NOT NULL,
                       role VARCHAR(20) NOT NULL,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE applicants (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          user_id BIGINT NOT NULL UNIQUE,
                          full_name VARCHAR(255),
                          gpa DECIMAL(3,2),
                          work_auth_status VARCHAR(100),
                          resume_path VARCHAR(500),
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                          CONSTRAINT fk_applicant_user
                              FOREIGN KEY (user_id)
                                  REFERENCES users(id)
                                  ON DELETE CASCADE
);

CREATE TABLE recruiters (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            user_id BIGINT NOT NULL UNIQUE,
                            company_name VARCHAR(255),
                            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                            CONSTRAINT fk_recruiter_user
                                FOREIGN KEY (user_id)
                                    REFERENCES users(id)
                                    ON DELETE CASCADE
);

CREATE TABLE skills (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        canonical_name VARCHAR(150) NOT NULL UNIQUE
);

CREATE TABLE skill_aliases (
                               id BIGINT AUTO_INCREMENT PRIMARY KEY,
                               skill_id BIGINT NOT NULL,
                               alias_name VARCHAR(150) NOT NULL UNIQUE,

                               CONSTRAINT fk_alias_skill
                                   FOREIGN KEY (skill_id)
                                       REFERENCES skills(id)
                                       ON DELETE CASCADE,

                               INDEX idx_alias(alias_name)
);

CREATE TABLE applicant_skills (
                                id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                applicant_id BIGINT NOT NULL,
                                skill_id BIGINT NOT NULL,

                                CONSTRAINT fk_applicantskill_applicant
                                    FOREIGN KEY (applicant_id)
                                        REFERENCES applicants(id)
                                        ON DELETE CASCADE,

                                CONSTRAINT fk_applicantskill_skill
                                    FOREIGN KEY (skill_id)
                                        REFERENCES skills(id)
                                        ON DELETE CASCADE,

                                CONSTRAINT uq_applicant_skill UNIQUE(applicant_id, skill_id)
);

CREATE TABLE postings (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          recruiter_id BIGINT NOT NULL,
                          title VARCHAR(255) NOT NULL,
                          description TEXT,
                          min_gpa DECIMAL(3,2),
                          work_auth_required VARCHAR(100),
                          location VARCHAR(150),
                          work_mode VARCHAR(20),
                          deadline DATE,
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                          CONSTRAINT fk_posting_recruiter
                              FOREIGN KEY (recruiter_id)
                                  REFERENCES recruiters(id)
                                  ON DELETE CASCADE
);

CREATE TABLE posting_required_skills (
                                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                         posting_id BIGINT NOT NULL,
                                         skill_id BIGINT NOT NULL,
                                         weight DECIMAL(3,2) DEFAULT 1.0,

                                         CONSTRAINT fk_prs_posting
                                             FOREIGN KEY (posting_id)
                                                 REFERENCES postings(id)
                                                 ON DELETE CASCADE,

                                         CONSTRAINT fk_prs_skill
                                             FOREIGN KEY (skill_id)
                                                 REFERENCES skills(id)
                                                 ON DELETE CASCADE,

                                         CONSTRAINT uq_posting_skill UNIQUE(posting_id, skill_id)
);

CREATE TABLE applications (
                              id BIGINT AUTO_INCREMENT PRIMARY KEY,
                              applicant_id BIGINT NOT NULL,
                              posting_id BIGINT NOT NULL,
                              status VARCHAR(20) DEFAULT 'APPLIED',
                              score DECIMAL(5,2),
                              applied_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                              CONSTRAINT fk_application_applicant
                                  FOREIGN KEY (applicant_id)
                                      REFERENCES applicants(id)
                                      ON DELETE CASCADE,

                              CONSTRAINT fk_application_posting
                                  FOREIGN KEY (posting_id)
                                      REFERENCES postings(id)
                                      ON DELETE CASCADE,

                              CONSTRAINT uq_applicant_posting UNIQUE(applicant_id, posting_id)
);

CREATE TABLE match_scores (
                              id BIGINT AUTO_INCREMENT PRIMARY KEY,
                              applicant_id BIGINT NOT NULL,
                              posting_id BIGINT NOT NULL,
                              score DECIMAL(5,2) NOT NULL,
                              breakdown_json LONGTEXT,
                              computed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                              CONSTRAINT fk_match_applicant
                                  FOREIGN KEY (applicant_id)
                                      REFERENCES applicants(id)
                                      ON DELETE CASCADE,

                              CONSTRAINT fk_match_posting
                                  FOREIGN KEY (posting_id)
                                      REFERENCES postings(id)
                                      ON DELETE CASCADE,

                              CONSTRAINT uq_score_pair UNIQUE(applicant_id, posting_id)
);