
package com.innerverse.project.Controller;

import com.innerverse.project.entity.Reflection;
import com.innerverse.project.repository.ReflectionRepository;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reflections")
@CrossOrigin(origins = {
        "http://127.0.0.1:5500",
        "http://localhost:5500"
})
public class ReflectionController {

    private final ReflectionRepository reflectionRepository;

    public ReflectionController(ReflectionRepository reflectionRepository) {
        this.reflectionRepository = reflectionRepository;
    }

    @PostMapping
    public ResponseEntity<?> saveReflection(
            @RequestBody Map<String, String> request) {

        String question = request.get("question");
        String answer = request.get("answer");
        String experienceTheme = request.get("experienceTheme");

        if (question == null || question.isBlank()
                || answer == null || answer.isBlank()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message",
                            "Question and answer are required."));
        }

        Reflection reflection = new Reflection(
                question,
                answer,
                experienceTheme
        );

        Reflection savedReflection =
                reflectionRepository.save(reflection);

        return ResponseEntity.ok(savedReflection);
    }

    @GetMapping
    public List<Reflection> getReflections() {
        return reflectionRepository.findAll();
    }
    @GetMapping("/theme/{experienceTheme}")
    public List<Reflection> getReflectionsByTheme(
            @PathVariable String experienceTheme) {

        return reflectionRepository
                .findByExperienceThemeOrderByCreatedAtDesc(experienceTheme);
    }
}
