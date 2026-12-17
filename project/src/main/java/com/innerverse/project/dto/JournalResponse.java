
    package com.innerverse.project.dto;
    import java.time.LocalDateTime;
    public class JournalResponse {

        private Long id;
        private String journalText;
        private String mood;
        private String aiEmotion;
        private Double aiConfidence;
        private String experienceTheme;
        private String experienceSummary;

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

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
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
        private LocalDateTime createdAt;

        public LocalDateTime getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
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

    }

