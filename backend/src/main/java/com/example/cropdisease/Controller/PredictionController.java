
package com.example.cropdisease.Controller;

import com.example.cropdisease.entity.PredictionHistory;
import com.example.cropdisease.repository.PredictionHistoryRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin("*")
public class PredictionController {

    @Autowired
    PredictionHistoryRepository historyRepo;

    @GetMapping("/history")
    public List<PredictionHistory> getHistory() {

        return historyRepo.findAll();
    }

    @PostMapping("/predict")
    public Map<String, String> predictDisease(
            @RequestParam("file") MultipartFile file) {

        Map<String, String> result =
                new HashMap<>();

        try {

            String flaskUrl =
                    "http://127.0.0.1:5000/predict";

            HttpHeaders headers =
                    new HttpHeaders();

            headers.setContentType(
                    MediaType.MULTIPART_FORM_DATA);

            MultiValueMap<String, Object> body =
                    new LinkedMultiValueMap<>();

            body.add(
                    "file",
                    new ByteArrayResource(file.getBytes()) {

                        @Override
                        public String getFilename() {

                            return file.getOriginalFilename();
                        }
                    });

            HttpEntity<MultiValueMap<String, Object>> requestEntity =
                    new HttpEntity<>(body, headers);

            RestTemplate restTemplate =
                    new RestTemplate();

            ResponseEntity<Map> response =
                    restTemplate.postForEntity(
                            flaskUrl,
                            requestEntity,
                            Map.class
                    );

            Map responseBody =
                    response.getBody();

            result.put(
                    "prediction",
                    responseBody.get("prediction").toString());

            result.put(
                    "symptoms",
                    responseBody.get("symptoms").toString());

            result.put(
                    "solution",
                    responseBody.get("solution").toString());

            result.put(
                    "confidence",
                    responseBody.get("confidence").toString());

            PredictionHistory history =
                    new PredictionHistory();

            history.setImageName(
                    file.getOriginalFilename());

            history.setPrediction(
                    responseBody.get("prediction").toString());

            history.setPredictedAt(
                    LocalDateTime.now());

            historyRepo.save(history);

            return result;
        }

        catch (Exception e) {

            e.printStackTrace();

            result.put(
                    "prediction",
                    "Error occurred");

            result.put(
                    "symptoms",
                    "-");

            result.put(
                    "solution",
                    "-");

            result.put(
                    "confidence",
                    "0%");

            return result;
        }
    }
}


