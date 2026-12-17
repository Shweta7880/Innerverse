package com.innerverse.project.service;

import com.innerverse.project.ai.EmotionAnalysisResponse;
import com.innerverse.project.ai.EmotionAnalysisService;
import com.innerverse.project.dto.JournalRequest;
import com.innerverse.project.dto.JournalResponse;
import com.innerverse.project.exception.JournalNotFoundException;
import com.innerverse.project.model.JournalEntry;
import com.innerverse.project.repository.JournalEntryRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.time.YearMonth;

@Service
public class InnerverseService {

    private final JournalEntryRepository repository;
    private final EmotionAnalysisService emotionAnalysisService;
    public InnerverseService(
            JournalEntryRepository repository,
            EmotionAnalysisService emotionAnalysisService) {

        this.repository = repository;
        this.emotionAnalysisService = emotionAnalysisService;
    }



    public JournalEntry processJournal(JournalRequest request) {

        JournalEntry journalEntry = new JournalEntry();

        journalEntry.setJournalText(request.getJournalText());

        try {
            EmotionAnalysisResponse result =
                    emotionAnalysisService.analyzeEmotion(request.getJournalText());

            String emotion = result.getAnalysis()
                    .getAnswers()
                    .getEmotion()
                    .getChoice();

            Double confidence = result.getAnalysis()
                    .getAnswers()
                    .getEmotion()
                    .getConfidence();

            String experienceTheme = result.getAnalysis()
                    .getAnswers()
                    .getExperience_theme()
                    .getChoice();

            journalEntry.setExperienceTheme(experienceTheme);
            journalEntry.setExperienceSummary(
                    generateExperienceSummary(request.getJournalText())
            );

            journalEntry.setAiEmotion(emotion);
            journalEntry.setAiConfidence(confidence);

            String detectedMood = mapEmotionToMood(emotion);

            journalEntry.setMood(detectedMood);

            System.out.println("AI Emotion: " + emotion);
            System.out.println("AI Confidence: " + confidence);
            System.out.println("Detected Mood: " + detectedMood);

        } catch (ResourceAccessException e) {

            System.out.println("AI service unavailable. Saving journal without AI analysis.");

            journalEntry.setMood("NEUTRAL");
            journalEntry.setExperienceTheme("other");
            journalEntry.setExperienceSummary(
                    generateExperienceSummary(request.getJournalText())
            );
        }

        return repository.save(journalEntry);
    }

    private String mapEmotionToMood(String emotion) {

        return switch (emotion) {
            case "sadness", "discouragement", "self_doubt",
                 "loneliness", "feeling_left_behind" -> "SAD";

            case "anxiety", "frustration" -> "ANXIOUS";

            case "joy" -> "HAPPY";

            case "calm", "mixed" -> "NEUTRAL";

            default -> "NEUTRAL";
        };
    }
    public JournalResponse convertToResponse(JournalEntry journalEntry) {

        JournalResponse response = new JournalResponse();
        response.setAiEmotion(journalEntry.getAiEmotion());
        response.setAiConfidence(journalEntry.getAiConfidence());
        response.setId(journalEntry.getId());
        response.setJournalText(journalEntry.getJournalText());
        response.setMood(journalEntry.getMood());
        response.setCreatedAt(journalEntry.getCreatedAt());
        response.setExperienceTheme(journalEntry.getExperienceTheme());
        response.setExperienceSummary(journalEntry.getExperienceSummary());
        return response;
    }
    public List<JournalEntry> getAllJournals() {
        return repository.findAll();
    }
    public JournalEntry getJournalById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new JournalNotFoundException("Journal not found with id: " + id));
    }
    public void deleteJournal(Long id) {

        JournalEntry journalEntry = repository.findById(id)
                .orElseThrow(() ->
                        new JournalNotFoundException(
                                "Journal not found with id: " + id));

        repository.delete(journalEntry);
    }

    public JournalEntry updateJournal(Long id, JournalRequest request) {

        JournalEntry existingJournal = repository.findById(id)
                .orElseThrow(() ->
                        new JournalNotFoundException(
                                "Journal not found with id: " + id));

        existingJournal.setJournalText(request.getJournalText());

        EmotionAnalysisResponse result =
                emotionAnalysisService.analyzeEmotion(request.getJournalText());

        String emotion = result.getAnalysis()
                .getAnswers()
                .getEmotion()
                .getChoice();

        Double confidence = result.getAnalysis()
                .getAnswers()
                .getEmotion()
                .getConfidence();

        String experienceTheme = result.getAnalysis()
                .getAnswers()
                .getExperience_theme()
                .getChoice();

        existingJournal.setAiEmotion(emotion);
        existingJournal.setAiConfidence(confidence);
        existingJournal.setExperienceTheme(experienceTheme);
        existingJournal.setExperienceSummary(
                generateExperienceSummary(request.getJournalText())
        );

        String detectedMood = mapEmotionToMood(emotion);

        existingJournal.setMood(detectedMood);

        return repository.save(existingJournal);
    }

    public List<JournalEntry> getJournalsByMood(String mood) {
        return repository.findByMood(mood);
    }
    public Map<String, Long> getMoodStats() {

        List<JournalEntry> journals = repository.findAll();

        return journals.stream()
                .collect(Collectors.groupingBy(
                        JournalEntry::getMood,
                        Collectors.counting()
                ));
    }
    public Map<String, Long> getWeeklyEmotionStats() {

        LocalDateTime sevenDaysAgo = LocalDateTime.now().minusDays(7);

        List<JournalEntry> journals =
                repository.findByCreatedAtAfter(sevenDaysAgo);

        return journals.stream()
                .filter(journal -> journal.getAiEmotion() != null)
                .collect(Collectors.groupingBy(
                        JournalEntry::getAiEmotion,
                        Collectors.counting()
                ));
    }
    public Map<String, Object> getMonthlyEmotionStats() {

        YearMonth currentMonth = YearMonth.now();
        YearMonth previousMonth = currentMonth.minusMonths(1);

        LocalDateTime currentStart = currentMonth
                .atDay(1)
                .atStartOfDay();

        LocalDateTime nextMonthStart = currentMonth
                .plusMonths(1)
                .atDay(1)
                .atStartOfDay();

        LocalDateTime previousStart = previousMonth
                .atDay(1)
                .atStartOfDay();

        List<JournalEntry> currentJournals =
                repository.findByCreatedAtGreaterThanEqualAndCreatedAtLessThan(
                        currentStart, nextMonthStart);

        List<JournalEntry> previousJournals =
                repository.findByCreatedAtGreaterThanEqualAndCreatedAtLessThan(
                        previousStart, currentStart);

        Map<String, Object> result = new LinkedHashMap<>();

        result.put("currentMonth", countEmotions(currentJournals));
        result.put("previousMonth", countEmotions(previousJournals));

        return result;
    }
    public List<Map<String, Object>> getRecurringPatterns() {

        List<JournalEntry> journals =
                repository.findAllByOrderByCreatedAtDesc();

        Map<String, List<JournalEntry>> groupedEntries =
                journals.stream()
                        .filter(journal ->
                                journal.getExperienceTheme() != null
                                        && !journal.getExperienceTheme().isBlank()
                        )
                        .collect(Collectors.groupingBy(
                                JournalEntry::getExperienceTheme,
                                LinkedHashMap::new,
                                Collectors.toList()
                        ));

        List<Map<String, Object>> recurringPatterns = new ArrayList<>();

        groupedEntries.entrySet().stream()
                .filter(entry -> entry.getValue().size() >= 3)
                .sorted((first, second) ->
                        Integer.compare(
                                second.getValue().size(),
                                first.getValue().size()
                        )
                )
                .forEach(entry -> {

                    Map<String, Object> pattern = new LinkedHashMap<>();

                    pattern.put("theme", entry.getKey());
                    pattern.put("count", entry.getValue().size());

                    pattern.put(
                            "journals",
                            entry.getValue().stream()
                                    .map(this::convertToResponse)
                                    .collect(Collectors.toList())
                    );

                    recurringPatterns.add(pattern);
                });

        return recurringPatterns;
    }

    private Map<String, Long> countEmotions(List<JournalEntry> journals) {

        return journals.stream()
                .filter(journal -> journal.getAiEmotion() != null)
                .collect(Collectors.groupingBy(
                        JournalEntry::getAiEmotion,
                        Collectors.counting()
                ));
    }
    public JournalEntry findSimilarPastJournal(Long currentId, String currentText) {

        Set<String> currentWords = extractMeaningfulWords(currentText);

        currentWords.removeAll(Set.of(
                "i", "am", "is", "are", "the", "a", "an",
                "and", "or", "to", "of", "in", "on", "my",
                "me", "it", "this", "that", "was", "were",
                "with", "for", "but", "have", "has"
        ));

        JournalEntry bestMatch = null;
        double bestScore = 0;

        List<JournalEntry> pastJournals =
                repository.findAllByOrderByCreatedAtDesc();

        for (JournalEntry past : pastJournals) {

            if (past.getId().equals(currentId)) {
                continue;
            }

            Set<String> pastWords = extractMeaningfulWords(past.getJournalText());
            pastWords.removeAll(Set.of(
                    "i", "am", "is", "are", "the", "a", "an",
                    "and", "or", "to", "of", "in", "on", "my",
                    "me", "it", "this", "that", "was", "were",
                    "with", "for", "but", "have", "has"
            ));

            Set<String> commonWords = new HashSet<>(currentWords);
            commonWords.retainAll(pastWords);

            Set<String> allWords = new HashSet<>(currentWords);
            allWords.addAll(pastWords);

            if (allWords.isEmpty()) {
                continue;
            }

            double score = (double) commonWords.size() / allWords.size();

            if (score > bestScore) {
                bestScore = score;
                bestMatch = past;
            }
        }

        if (bestScore >= 0.25) {
            return bestMatch;
        }

        return null;
    }
    private Set<String> extractMeaningfulWords(String text) {

        Set<String> words = new HashSet<>(
                List.of(text.toLowerCase().split("\\W+"))
        );

        words.removeAll(Set.of(
                "i", "am", "is", "are", "the", "a", "an",
                "and", "or", "to", "of", "in", "on", "my",
                "me", "it", "this", "that", "was", "were",
                "with", "for", "but", "have", "has"
        ));

        return words;
    }

    private String generateExperienceSummary(String journalText) {

        if (journalText == null || journalText.isBlank()) {
            return "";
        }

        String[] sentences = journalText.trim().split("(?<=[.!?])\\s+");

        if (sentences.length <= 2) {
            return journalText.trim();
        }

        Set<String> stopWords = Set.of(
                "i", "am", "is", "are", "the", "a", "an",
                "and", "or", "to", "of", "in", "on", "my",
                "me", "it", "this", "that", "was", "were",
                "with", "for", "but", "have", "has", "had",
                "be", "been", "being", "do", "did", "does",
                "so", "very", "really", "just"
        );

        List<String> meaningfulSentences = new ArrayList<>();
        List<Integer> scores = new ArrayList<>();

        for (String sentence : sentences) {

            Set<String> words = new HashSet<>(
                    Arrays.asList(sentence.toLowerCase().split("\\W+"))
            );

            words.removeAll(stopWords);

            meaningfulSentences.add(sentence.trim());
            scores.add(words.size());
        }

        List<Integer> selectedIndexes = new ArrayList<>();

        for (int i = 0; i < scores.size(); i++) {
            if (scores.get(i) >= 3) {
                selectedIndexes.add(i);
            }
        }
        if (selectedIndexes.isEmpty()) {
            return sentences[0].trim();
        }
        selectedIndexes.sort(
                Comparator.comparingInt(scores::get).reversed()
        );

        if (selectedIndexes.size() > 2) {
            selectedIndexes = selectedIndexes.subList(0, 2);
        }

        selectedIndexes.sort(Integer::compareTo);

        return selectedIndexes.stream()
                .map(meaningfulSentences::get)
                .collect(Collectors.joining(" "));
    }

}