package com.innerverse.project.repository;

import com.innerverse.project.model.JournalEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface JournalEntryRepository extends JpaRepository<JournalEntry, Long> {

    List<JournalEntry> findByMood(String mood);

    List<JournalEntry> findAllByOrderByCreatedAtDesc();

    List<JournalEntry> findByCreatedAtAfter(LocalDateTime startDate);

    List<JournalEntry> findByCreatedAtGreaterThanEqualAndCreatedAtLessThan(
            LocalDateTime startDate,
            LocalDateTime endDate
    );

    List<JournalEntry> findByExperienceTheme(String experienceTheme);
}