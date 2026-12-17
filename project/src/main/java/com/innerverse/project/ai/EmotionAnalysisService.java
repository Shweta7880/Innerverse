
package com.innerverse.project.ai;

import com.innerverse.project.repository.JournalEntryRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;


@Service
public class EmotionAnalysisService {

    private final RestClient restClient;


    public EmotionAnalysisService() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8000")
                .build();
    }

    public EmotionAnalysisResponse analyzeEmotion(String journalText) {

        return restClient.post()
                .uri("/analyze")
                .body(java.util.Map.of("journalText", journalText))
                .retrieve()
                .body(EmotionAnalysisResponse.class);
    }
}
