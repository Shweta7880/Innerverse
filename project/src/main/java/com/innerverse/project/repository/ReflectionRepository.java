
package com.innerverse.project.repository;

import com.innerverse.project.entity.Reflection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReflectionRepository
        extends JpaRepository<Reflection, Long> {
    List<Reflection> findByExperienceThemeOrderByCreatedAtDesc(String experienceTheme);
}
