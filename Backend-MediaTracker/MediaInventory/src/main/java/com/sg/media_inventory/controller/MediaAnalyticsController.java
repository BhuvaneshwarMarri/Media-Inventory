package com.sg.media_inventory.controller;

import com.sg.media_inventory.dto.MediaAnalyticsResponse;
import com.sg.media_inventory.service.MediaAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/media/analytics")
@RequiredArgsConstructor
public class MediaAnalyticsController {

    private final MediaAnalyticsService mediaAnalyticsService;

    @GetMapping
    public ResponseEntity<MediaAnalyticsResponse> getAnalytics() {
        MediaAnalyticsResponse response = mediaAnalyticsService.collectAnalytics();
        return ResponseEntity.ok(response);
    }
}
