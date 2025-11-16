package com.sg.media_inventory.service;

import com.sg.media_inventory.dto.CreateMediaRequest;
import com.sg.media_inventory.dto.MediaDto;
import com.sg.media_inventory.dto.UpdateMediaRequest;
import com.sg.media_inventory.enums.MediaGenre;
import com.sg.media_inventory.enums.MediaStatus;
import com.sg.media_inventory.enums.MediaType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface MediaService {
    MediaDto createMedia(CreateMediaRequest request);

    MediaDto updateMedia(UUID id, UpdateMediaRequest request);

    void deleteMedia(UUID id);

    MediaDto getMedia(UUID id);

    Page<MediaDto> searchMedia(
            String name,
            MediaType type,
            MediaStatus status,
            MediaGenre genre,
            String sortBy,
            String direction,
            int page
    );

}
