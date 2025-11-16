package com.sg.media_inventory.service.impl;

import com.sg.media_inventory.dto.MediaAnalyticsResponse;
import com.sg.media_inventory.dto.MediaGenreAnalyticsDto;
import com.sg.media_inventory.dto.MediaStatusAnalyticsDto;
import com.sg.media_inventory.dto.MediaTypeAnalyticsDto;
import com.sg.media_inventory.enums.MediaGenre;
import com.sg.media_inventory.enums.MediaStatus;
import com.sg.media_inventory.enums.MediaType;
import com.sg.media_inventory.repository.MediaRepository;
import com.sg.media_inventory.service.MediaAnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MediaAnalyticsServiceImpl implements MediaAnalyticsService {

    private final MediaRepository mediaRepository;

    @Override
    public MediaAnalyticsResponse collectAnalytics() {
        long totalMedia = mediaRepository.count();

        // ---------------------------
        // TYPE ANALYTICS
        // ---------------------------
        List<MediaTypeAnalyticsDto> typeAnalytics =
                Arrays.stream(MediaType.values())
                        .map(type -> new MediaTypeAnalyticsDto(
                                type.name(),
                                mediaRepository.countByType(type)
                        ))
                        .toList();

        // ---------------------------
        // STATUS ANALYTICS
        // ---------------------------
        List<MediaStatusAnalyticsDto> statusAnalytics =
                Arrays.stream(MediaStatus.values())
                        .map(status -> new MediaStatusAnalyticsDto(
                                status.name(),
                                mediaRepository.countByStatus(status)
                        ))
                        .toList();

        // ---------------------------
        // GENRE ANALYTICS
        // ---------------------------
        List<MediaGenreAnalyticsDto> genreAnalytics =
                Arrays.stream(MediaGenre.values())
                        .map(genre -> new MediaGenreAnalyticsDto(
                                genre.name(),
                                mediaRepository.countByGenre(genre)
                        ))
                        .toList();

        return new MediaAnalyticsResponse(
                totalMedia,
                typeAnalytics,
                genreAnalytics,
                statusAnalytics
        );
    }
}
