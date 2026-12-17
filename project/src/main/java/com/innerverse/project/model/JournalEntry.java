
package com.innerverse.project.model;

import jakarta.persistence.*;
import com.innerverse.project.entity.User;
import java.time.LocalDateTime;

@Entity
public class JournalEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 10000)
    private String journalText;

    private String mood;

    private String aiEmotion;
    private Double aiConfidence;
    private String experienceTheme;
    private String experienceSummary;

    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = true)
    private User user;

    public JournalEntry() {
    }

    public JournalEntry(String journalText, String mood) {
        this.journalText = journalText;
        this.mood = mood;
    }

    public Long getId() {
        return id;
    }

    public String getJournalText() {
        return journalText;
    }

    public void setJournalText(String journalText) {
        this.journalText = journalText;
    }

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getAiEmotion() {
        return aiEmotion;
    }

    public void setAiEmotion(String aiEmotion) {
        this.aiEmotion = aiEmotion;
    }

    public Double getAiConfidence() {
        return aiConfidence;
    }

    public void setAiConfidence(Double aiConfidence) {
        this.aiConfidence = aiConfidence;
    }

    public String getExperienceTheme() {
        return experienceTheme;
    }

    public void setExperienceTheme(String experienceTheme) {
        this.experienceTheme = experienceTheme;
    }

    public String getExperienceSummary() {
        return experienceSummary;
    }

    public void setExperienceSummary(String experienceSummary) {
        this.experienceSummary = experienceSummary;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @PrePersist
    public void setCreationTime() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }
}
