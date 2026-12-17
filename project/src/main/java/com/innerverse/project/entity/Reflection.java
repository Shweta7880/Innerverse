
package com.innerverse.project.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "reflections")
public class Reflection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 2000)
    private String question;

    @Column(nullable = false, length = 5000)
    private String answer;

    @Column(length = 100)
    private String experienceTheme;

    private LocalDateTime createdAt;

    public Reflection() {
    }

    public Reflection(String question, String answer, String experienceTheme) {
        this.question = question;
        this.answer = answer;
        this.experienceTheme = experienceTheme;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }
    public String getExperienceTheme() {
        return experienceTheme;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
