
package com.innerverse.project.ai;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class EmotionAnalysisResponse {

    private String journal;
    private Analysis analysis;

    public String getJournal() {
        return journal;
    }

    public void setJournal(String journal) {
        this.journal = journal;
    }

    public Analysis getAnalysis() {
        return analysis;
    }

    public void setAnalysis(Analysis analysis) {
        this.analysis = analysis;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Analysis {

        private Answers answers;

        public Answers getAnswers() {
            return answers;
        }

        public void setAnswers(Answers answers) {
            this.answers = answers;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Answers {

        private Emotion emotion;
        private ExperienceTheme experience_theme;

        public Emotion getEmotion() {
            return emotion;
        }

        public void setEmotion(Emotion emotion) {
            this.emotion = emotion;
        }

        public ExperienceTheme getExperience_theme() {
            return experience_theme;
        }

        public void setExperience_theme(ExperienceTheme experience_theme) {
            this.experience_theme = experience_theme;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Emotion {

        private String choice;
        private Double confidence;

        public String getChoice() {
            return choice;
        }

        public void setChoice(String choice) {
            this.choice = choice;
        }

        public Double getConfidence() {
            return confidence;
        }

        public void setConfidence(Double confidence) {
            this.confidence = confidence;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ExperienceTheme {

        private String choice;
        private Double confidence;

        public String getChoice() {
            return choice;
        }

        public void setChoice(String choice) {
            this.choice = choice;
        }

        public Double getConfidence() {
            return confidence;
        }

        public void setConfidence(Double confidence) {
            this.confidence = confidence;
        }
    }
}
