package com.sg.media_inventory.service.impl;

import com.sg.media_inventory.dto.CreateMediaRequest;
import com.sg.media_inventory.dto.MediaDto;
import com.sg.media_inventory.dto.UpdateMediaRequest;
import com.sg.media_inventory.entity.Media;
import com.sg.media_inventory.enums.MediaGenre;
import com.sg.media_inventory.enums.MediaStatus;
import com.sg.media_inventory.enums.MediaType;
import com.sg.media_inventory.exceptions.ResourceNotFoundException;
import com.sg.media_inventory.repository.MediaRepository;
import com.sg.media_inventory.service.MediaService;
import com.sg.media_inventory.specification.MediaSpecification;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MediaServiceImpl implements MediaService {

    private final MediaRepository mediaRepository;
    private final ModelMapper mapper;

    private static final int DEFAULT_PAGE_SIZE = 20;

    @Override
    public MediaDto createMedia(CreateMediaRequest request) {
        Media media = mapper.map(request, Media.class);
        Media saved = mediaRepository.save(media);
        return mapper.map(saved, MediaDto.class);
    }

    @Override
    public MediaDto updateMedia(UUID id, UpdateMediaRequest request) {
        Media media = mediaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Media not found"));
        mapper.map(request, media);
        Media updated = mediaRepository.save(media);
        return mapper.map(updated, MediaDto.class);
    }

    @Override
    public void deleteMedia(UUID id) {
        Media media = mediaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Media not found with id " + id));

        mediaRepository.delete(media);
    }

    @Override
    public MediaDto getMedia(UUID id) {
        Media media = mediaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Media not found with id " + id));

        return mapper.map(media, MediaDto.class);
    }

    @Override
    public Page<MediaDto> searchMedia(
            String name,
            MediaType type,
            MediaStatus status,
            MediaGenre genre,
            String sortBy,
            String direction,
            int page
    ) {

        String sortField = (sortBy == null || sortBy.isBlank()) ? "createdAt" : sortBy;
        String sortDir = (direction == null || direction.isBlank()) ? "DESC" : direction;

        Pageable pageable = PageRequest.of(
                page,
                DEFAULT_PAGE_SIZE,
                Sort.by(Sort.Direction.fromString(sortDir), sortField)
        );

        // New non-deprecated style
        Specification<Media> spec = Specification.allOf(
                MediaSpecification.nameContains(name),
                MediaSpecification.typeEquals(type),
                MediaSpecification.statusEquals(status),
                MediaSpecification.genreContains(genre)
        );

        Page<Media> mediaPage = mediaRepository.findAll(spec, pageable);

        return mediaPage.map(media -> mapper.map(media, MediaDto.class));
    }

}
