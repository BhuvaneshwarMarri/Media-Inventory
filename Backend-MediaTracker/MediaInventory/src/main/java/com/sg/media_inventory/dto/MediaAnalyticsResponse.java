package com.sg.media_inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class MediaAnalyticsResponse {
    private long totalMedia;
    private List<MediaTypeAnalyticsDto> typeAnalytics;
    private List<MediaGenreAnalyticsDto> genreAnalytics;
    private List<MediaStatusAnalyticsDto> statusAnalytics;
}
